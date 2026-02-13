import React, { useState } from "react";
import axios from "axios";
export const Home = () => {
  const [isCodeCreated, setIsCodeCreated] = useState(false);
  const [shortUrl, setShortUrl] = useState("http://localhost:5173/");
  const [error, setError] = useState("");
  const [originalUrl, setOriginalUrl] = useState("");
  const [copied, setCopied] = useState(false);

  const handleCopy = async () => {
    try {
      await navigator.clipboard.writeText(shortUrl);
      setCopied(true);
      setTimeout(() => setCopied(false), 2000);
    } catch (error) {
      console.log(error);
    }
  };
  const onSubmitHandler = async (e) => {
    e.preventDefault();

    if (!originalUrl.trim()) {
      setError("Please enter a valid URL");
      return;
    }

    try {
      setIsCodeCreated(false);
      setCopied(false);
      setError("");

      const { data } = await axios.post("http://localhost:8080/generate", {
        originalUrl: originalUrl,
      });
      console.log(data);
      setShortUrl(data.shortUrl);
      setIsCodeCreated(true);
    } catch (error) {
      console.error(error);

      setError(
        error.response?.data?.error ||
          error.response?.data?.message ||
          error.message ||
          "Something went wrong",
      );
    }
  };

  return (
    <div className="flex min-h-screen items-center justify-center bg-amber-50">
      <div className="w-full max-w-md rounded-xl bg-white px-8 py-6 shadow-xl">
        <form className="space-y-5" onSubmit={onSubmitHandler}>
          <div className="flex flex-col gap-2">
            <label htmlFor="url" className="text-sm font-medium text-gray-700">
              Enter URL
            </label>

            <input
              type="text"
              id="url"
              value={originalUrl}
              onChange={(e) => setOriginalUrl(e.target.value)}
              placeholder="https://example.com"
              className="rounded-md border border-gray-300 px-3 py-2 text-sm outline-none focus:border-indigo-500 focus:ring-2 focus:ring-indigo-200"
            />
          </div>

          <button className="w-full rounded-md bg-indigo-500 py-2.5 text-sm font-semibold text-white transition hover:bg-indigo-600">
            Shorten URL
          </button>
          {error && (
            <p className="mt-3 text-center text-sm text-red-500">{error}</p>
          )}
        </form>

        {isCodeCreated && (
          <div className="mt-6 space-y-3 rounded-md bg-gray-900 px-4 py-4">
            <p className="text-center text-sm text-green-400">
              Short link generated
            </p>

            <pre className="overflow-x-auto rounded bg-gray-800 px-3 py-2 text-sm text-white">
              <code>{shortUrl}</code>
            </pre>

            <button
              onClick={handleCopy}
              className="w-full rounded-md bg-indigo-500 py-2 text-sm font-medium text-white transition hover:bg-indigo-600"
            >
              {copied ? "Copied!" : "Copy"}
            </button>
          </div>
        )}
      </div>
    </div>
  );
};
