import { useEffect, useState } from "react";
import api from "../services/api";

import Navbar from "../components/Navbar";
import UploadBox from "../components/UploadBox";
import DocumentSidebar from "../components/DocumentSidebar";
import ChatBox from "../components/ChatBox";

export default function Home() {
  const [documents, setDocuments] = useState([]);
  const [selectedDocument, setSelectedDocument] = useState(null);

  const fetchDocuments = async () => {
    try {
      const res = await api.get("/documents");
      setDocuments(res.data);
    } catch (err) {
      console.error("Failed to fetch documents", err);
    }
  };

  useEffect(() => {
    fetchDocuments();
  }, []);

  return (
    <div className="min-h-screen bg-slate-950 text-white">
      <Navbar />

      <div className="flex h-[calc(100vh-72px)]">
        {/* Left Sidebar */}
        <div className="w-80 border-r border-slate-800 flex flex-col bg-slate-900">

          <div className="p-5 border-b border-slate-800">
            <UploadBox onUploadSuccess={fetchDocuments} />
          </div>

          <DocumentSidebar
            documents={documents}
            selectedDocument={selectedDocument}
            setSelectedDocument={setSelectedDocument}
            onDelete={fetchDocuments}
          />
        </div>

        {/* Chat Section */}
        <div className="flex-1">
          <ChatBox selectedDocument={selectedDocument} />
        </div>
      </div>
    </div>
  );
}