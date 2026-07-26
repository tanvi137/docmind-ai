import { useEffect, useRef, useState } from "react";
import ReactMarkdown from "react-markdown";
import api from "../services/api";

export default function ChatBox({ selectedDocument }) {
  const [question, setQuestion] = useState("");
  const [messages, setMessages] = useState([]);
  const [loading, setLoading] = useState(false);

  const bottomRef = useRef(null);

  useEffect(() => {
    bottomRef.current?.scrollIntoView({
      behavior: "smooth",
    });
  }, [messages, loading]);

  const askAI = async () => {
    if (!question.trim()) return;

    const userQuestion = question;

    setMessages((prev) => [
      ...prev,
      {
        sender: "user",
        text: userQuestion,
      },
    ]);

    setQuestion("");
    setLoading(true);

    try {
      let response;

      if (selectedDocument) {
        response = await api.post("/chat/document", {
          documentId: selectedDocument.id,
          question: userQuestion,
        });
      } else {
        response = await api.post("/chat", {
          question: userQuestion,
        });
      }

      setMessages((prev) => [
        ...prev,
        {
          sender: "ai",
          text: response.data.answer,
        },
      ]);
    } catch (err) {
      console.error(err);

      setMessages((prev) => [
        ...prev,
        {
          sender: "ai",
          text: "❌ Unable to get response from AI.",
        },
      ]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="flex flex-col h-full bg-slate-950">

      {/* Header */}

      <div className="border-b border-slate-800 p-5">
        <h2 className="text-2xl font-bold text-cyan-400">
          💬 DocMind AI
        </h2>

        {selectedDocument ? (
          <p className="text-slate-400 mt-2">
            Selected Document:
            <span className="text-white font-medium">
              {" "}
              {selectedDocument.fileName}
            </span>
          </p>
        ) : (
          <p className="text-slate-500 mt-2">
            Ask questions from all uploaded documents.
          </p>
        )}
      </div>

      {/* Messages */}

      <div className="flex-1 overflow-y-auto p-8 space-y-6">

        {messages.length === 0 && (
          <div className="text-center text-slate-500 mt-24">
            <h2 className="text-3xl font-bold mb-3">
              👋 Welcome to DocMind AI
            </h2>

            <p>
              Upload PDFs and start asking questions.
            </p>
          </div>
        )}

        {messages.map((msg, index) => (
          <div
            key={index}
            className={`flex ${
              msg.sender === "user"
                ? "justify-end"
                : "justify-start"
            }`}
          >
            <div
              className={`max-w-3xl rounded-2xl px-5 py-4 ${
                msg.sender === "user"
                  ? "bg-cyan-500 text-white"
                  : "bg-slate-800 text-gray-100"
              }`}
            >
              <ReactMarkdown>
                {msg.text}
              </ReactMarkdown>
            </div>
          </div>
        ))}

        {loading && (
          <div className="flex justify-start">
            <div className="rounded-2xl bg-slate-800 px-5 py-4">

              <div className="flex gap-2">

                <div className="h-2 w-2 rounded-full bg-cyan-400 animate-bounce"></div>

                <div
                  className="h-2 w-2 rounded-full bg-cyan-400 animate-bounce"
                  style={{ animationDelay: "0.2s" }}
                ></div>

                <div
                  className="h-2 w-2 rounded-full bg-cyan-400 animate-bounce"
                  style={{ animationDelay: "0.4s" }}
                ></div>

              </div>

            </div>
          </div>
        )}

        <div ref={bottomRef}></div>

      </div>

      {/* Input */}

      <div className="border-t border-slate-800 p-5">

        <div className="flex gap-3">

          <textarea
            rows={2}
            placeholder="Ask a question..."
            value={question}
            onChange={(e) => setQuestion(e.target.value)}
            onKeyDown={(e) => {
              if (e.key === "Enter" && !e.shiftKey) {
                e.preventDefault();
                askAI();
              }
            }}
            className="flex-1 rounded-xl bg-slate-900 border border-slate-700 p-4 outline-none resize-none focus:border-cyan-400"
          />

          <button
            onClick={askAI}
            disabled={loading}
            className="rounded-xl bg-cyan-500 px-8 font-semibold hover:bg-cyan-600 disabled:bg-slate-600"
          >
            Send
          </button>

        </div>

      </div>

    </div>
  );
}