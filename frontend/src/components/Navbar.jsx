export default function Navbar() {
  return (
    <nav className="h-[72px] border-b border-slate-800 bg-slate-900 px-8 flex items-center justify-between">
      <div>
        <h1 className="text-2xl font-bold text-cyan-400">
          📄 DocMind AI
        </h1>

        <p className="text-sm text-slate-400">
          Chat with your documents using AI
        </p>
      </div>

      <div className="flex items-center gap-4">
        <span className="rounded-full bg-cyan-500 px-4 py-2 text-sm font-medium">
          Spring AI + React
        </span>
      </div>
    </nav>
  );
}