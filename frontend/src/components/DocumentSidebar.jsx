import api from "../services/api";

export default function DocumentSidebar({
  documents,
  selectedDocument,
  setSelectedDocument,
  onDelete,
}) {
  const deleteDocument = async (id) => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete this document?"
    );

    if (!confirmDelete) return;

    try {
      await api.delete(`/documents/${id}`);

      if (selectedDocument?.id === id) {
        setSelectedDocument(null);
      }

      onDelete();
    } catch (error) {
      console.error(error);
      alert("Unable to delete document.");
    }
  };

  return (
    <div className="flex-1 overflow-y-auto p-5">
      <h2 className="text-xl font-bold text-cyan-400 mb-5">
        📄 Uploaded Documents
      </h2>

      {documents.length === 0 ? (
        <div className="text-slate-400 text-center mt-10">
          No documents uploaded yet.
        </div>
      ) : (
        <div className="space-y-3">
          {documents.map((doc) => (
            <div
              key={doc.id}
              onClick={() => setSelectedDocument(doc)}
              className={`rounded-xl border cursor-pointer transition-all duration-200 p-4 ${
                selectedDocument?.id === doc.id
                  ? "border-cyan-400 bg-slate-800"
                  : "border-slate-700 bg-slate-900 hover:bg-slate-800"
              }`}
            >
              <div className="flex justify-between items-start gap-3">
                <div className="flex-1 overflow-hidden">
                  <h3 className="font-semibold truncate">
                    📄 {doc.fileName}
                  </h3>

                  <p className="text-sm text-slate-400 mt-1">
                    {(doc.fileSize / 1024).toFixed(2)} KB
                  </p>
                </div>

                <button
                  onClick={(e) => {
                    e.stopPropagation();
                    deleteDocument(doc.id);
                  }}
                  className="text-red-400 hover:text-red-600 transition"
                  title="Delete document"
                >
                  🗑️
                </button>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}