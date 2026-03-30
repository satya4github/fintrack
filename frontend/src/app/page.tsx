export default function Home() {
  return (
    <div className="flex flex-col flex-1 bg-zinc-50 font-sans dark:bg-zinc-950">
      {/* Header */}
      <header className="border-b border-zinc-200 bg-white px-6 py-4 dark:border-zinc-800 dark:bg-zinc-900">
        <div className="mx-auto flex max-w-7xl items-center justify-between">
          <h1 className="text-xl font-bold text-zinc-900 dark:text-zinc-50">
            FinTrack
          </h1>
          <nav className="flex items-center gap-6 text-sm font-medium text-zinc-600 dark:text-zinc-400">
            <span className="text-zinc-900 dark:text-zinc-50">Dashboard</span>
            <span>Accounts</span>
            <span>Transactions</span>
            <span>Budgets</span>
          </nav>
        </div>
      </header>

      {/* Main Content */}
      <main className="mx-auto w-full max-w-7xl flex-1 px-6 py-8">
        <h2 className="mb-6 text-2xl font-semibold text-zinc-900 dark:text-zinc-50">
          Dashboard
        </h2>

        {/* Summary Cards */}
        <div className="mb-8 grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-4">
          <div className="rounded-lg border border-zinc-200 bg-white p-6 dark:border-zinc-800 dark:bg-zinc-900">
            <p className="text-sm font-medium text-zinc-500 dark:text-zinc-400">Net Worth</p>
            <p className="mt-1 text-2xl font-bold text-zinc-900 dark:text-zinc-50">--</p>
          </div>
          <div className="rounded-lg border border-zinc-200 bg-white p-6 dark:border-zinc-800 dark:bg-zinc-900">
            <p className="text-sm font-medium text-zinc-500 dark:text-zinc-400">Total Assets</p>
            <p className="mt-1 text-2xl font-bold text-green-600">--</p>
          </div>
          <div className="rounded-lg border border-zinc-200 bg-white p-6 dark:border-zinc-800 dark:bg-zinc-900">
            <p className="text-sm font-medium text-zinc-500 dark:text-zinc-400">Total Liabilities</p>
            <p className="mt-1 text-2xl font-bold text-red-600">--</p>
          </div>
          <div className="rounded-lg border border-zinc-200 bg-white p-6 dark:border-zinc-800 dark:bg-zinc-900">
            <p className="text-sm font-medium text-zinc-500 dark:text-zinc-400">Linked Accounts</p>
            <p className="mt-1 text-2xl font-bold text-zinc-900 dark:text-zinc-50">0</p>
          </div>
        </div>

        {/* Empty State */}
        <div className="rounded-lg border-2 border-dashed border-zinc-300 bg-white p-12 text-center dark:border-zinc-700 dark:bg-zinc-900">
          <p className="text-lg font-medium text-zinc-600 dark:text-zinc-400">
            No accounts linked yet
          </p>
          <p className="mt-2 text-sm text-zinc-500 dark:text-zinc-500">
            Link your bank accounts to start tracking your finances.
          </p>
        </div>
      </main>
    </div>
  );
}
