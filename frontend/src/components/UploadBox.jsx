import { useState } from "react";
import api from "../services/api";

export default function UploadBox({ onUploadSuccess }) {
  const [selectedFile, setSelectedFile] = useState(null);
  const [dragActive, setDragActive] = useState(false);
  const [uploading, setUploading] = useState(false);
  const [progress, setProgress] = useState(0);
  const [message, setMessage] = useState("");

  const handleFile = (file) => {
    if (!file) return;

    if (file.type !== "application/pdf") {
      setMessage("❌ Please select a PDF file.");
      return;
    }

    setSelectedFile(file);
    setMessage("");
  };

  const handleDrop = (e) => {
    e.preventDefault();
    setDragActive(false);

    if (e.dataTransfer.files.length > 0) {
      handleFile(e.dataTransfer.files[0]);
    }
  };

  const uploadFile = async () => {
    if (!selectedFile) {
      setMessage("⚠️ Please choose a PDF first.");
      return;
    }

    const formData = new FormData();
    formData.append("file", selectedFile);

    try {
      setUploading(true);
      setProgress(0);

      const response = await api.post("/documents/upload", formData, {
        headers: {
          "Content-Type": "multipart/form-data",
        },
        onUploadProgress: (event) => {
          if (event.total) {
            setProgress(
              Math.round((event.loaded * 100) / event.total)
            );
          }
        },
      });

      setMessage(`✅ ${response.data.message}`);
      setSelectedFile(null);
      setProgress(100);

      if (onUploadSuccess) {
        onUploadSuccess();
      }
    } catch (err) {
      console.error(err);
      setMessage("❌ Upload failed.");
    } finally {
      setUploading(false);
    }
  };

  return (
    <div className="space-y-4">
      <h2 className="text-xl font-bold text-cyan-400">
        Upload PDF
      </h2>

      <div
        className={`border-2 border-dashed rounded-xl p-6 text-center transition ${
          dragActive
            ? "border-cyan-400 bg-slate-800"
            : "border-slate-600"
        }`}
        onDragOver={(e) => {
          e.preventDefault();
          setDragActive(true);
        }}
        onDragLeave={() => setDragActive(false)}
        onDrop={handleDrop}
      >
        <input
          type="file"
          accept=".pdf"
          onChange={(e) => handleFile(e.target.files[0])}
          className="hidden"
          id="pdfUpload"
        />

        <label
          htmlFor="pdfUpload"
          className="cursor-pointer block"
        >
          <div className="text-5xl mb-3">📄</div>

          <p className="font-medium">
            Drag & Drop PDF
          </p>

          <p className="text-sm text-slate-400 mt-2">
            or click to browse
          </p>
        </label>
      </div>

      {selectedFile && (
        <div className="rounded-lg bg-slate-800 p-3">
          <p className="text-green-400">
            {selectedFile.name}
          </p>
        </div>
      )}

      {uploading && (
        <div>
          <div className="flex justify-between text-sm mb-2">
            <span>Uploading...</span>
            <span>{progress}%</span>
          </div>

          <div className="h-2 bg-slate-700 rounded-full">
            <div
              className="h-2 bg-cyan-500 rounded-full transition-all"
              style={{ width: `${progress}%` }}
            />
          </div>
        </div>
      )}

      <button
        onClick={uploadFile}
        disabled={uploading}
        className="w-full rounded-lg bg-cyan-500 py-3 font-semibold hover:bg-cyan-600 disabled:bg-slate-600"
      >
        {uploading ? "Uploading..." : "Upload PDF"}
      </button>

      {message && (
        <div
          className={`rounded-lg p-3 text-center ${
            message.startsWith("✅")
              ? "bg-green-900/30 border border-green-600 text-green-300"
              : "bg-red-900/30 border border-red-600 text-red-300"
          }`}
        >
          {message}
        </div>
      )}
    </div>
  );
}