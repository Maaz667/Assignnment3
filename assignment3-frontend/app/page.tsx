"use client";

import { useEffect, useState } from "react";
import Link from "next/link";

type Book = {
  itemId: string;
  isbn: string;
  bookTitle: string;
  pageCount: number;
  lateFeeUsd: number;
  available: boolean;
};

export default function Home() {
  const [books, setBooks] = useState<Book[]>([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/books")
        .then((res) => res.json())
        .then((data) => setBooks(data));
  }, []);

  const deleteBook = async (id: string) => {
    await fetch(`http://localhost:8080/api/books/${id}`, {
      method: "DELETE",
    });
    setBooks(books.filter((b) => b.itemId !== id));
  };

  return (
      <div className="p-10">
        <h1 className="text-3xl font-bold mb-6">Library Books</h1>

        <Link
            href="/books/new"
            className="px-4 py-2 bg-blue-600 text-white rounded"
        >
          Add New Book
        </Link>

        <table className="mt-6 w-full border">
          <thead>
          <tr className="bg-gray-100">
            <th className="p-2 border">ID</th>
            <th className="p-2 border">Title</th>
            <th className="p-2 border">ISBN</th>
            <th className="p-2 border">Pages</th>
            <th className="p-2 border">Late Fee</th>
            <th className="p-2 border">Available</th>
            <th className="p-2 border">Actions</th>
          </tr>
          </thead>
          <tbody>
          {books.map((b) => (
              <tr key={b.itemId}>
                <td className="p-2 border">{b.itemId}</td>
                <td className="p-2 border">{b.bookTitle}</td>
                <td className="p-2 border">{b.isbn}</td>
                <td className="p-2 border">{b.pageCount}</td>
                <td className="p-2 border">${b.lateFeeUsd}</td>
                <td className="p-2 border">{b.available ? "Yes" : "No"}</td>
                <td className="p-2 border flex gap-2">
                  <Link
                      href={`/books/${b.itemId}/edit`}
                      className="px-3 py-1 bg-yellow-500 text-white rounded"
                  >
                    Edit
                  </Link>
                  <button
                      onClick={() => deleteBook(b.itemId)}
                      className="px-3 py-1 bg-red-600 text-white rounded"
                  >
                    Delete
                  </button>
                </td>
              </tr>
          ))}
          </tbody>
        </table>
      </div>
  );
}



