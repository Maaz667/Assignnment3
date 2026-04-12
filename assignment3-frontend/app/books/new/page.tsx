"use client";

import { useForm } from "react-hook-form";
import { zodResolver } from "@hookform/resolvers/zod";
import { bookSchema, BookForm } from "../schema";
import { useRouter } from "next/navigation";

export default function NewBook() {
    const router = useRouter();

    const form = useForm<BookForm>({
        resolver: zodResolver(bookSchema),
        defaultValues: {
            itemId: "",
            isbn: "",
            bookTitle: "",
            pageCount: 0,
            lateFeeUsd: 0,
            available: true,
        },
    });

    const onSubmit = async (data: BookForm) => {
        await fetch("http://localhost:8080/api/books", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(data),
        });

        router.push("/");
    };

    return (
        <div className="p-10">
            <h1 className="text-2xl font-bold mb-4">Add New Book</h1>

            <form onSubmit={form.handleSubmit(onSubmit)} className="flex flex-col gap-4">
                <input {...form.register("itemId")} placeholder="Item ID" className="border p-2" />
                <input {...form.register("isbn")} placeholder="ISBN" className="border p-2" />
                <input {...form.register("bookTitle")} placeholder="Title" className="border p-2" />
                <input type="number" {...form.register("pageCount", { valueAsNumber: true })} placeholder="Page Count" className="border p-2" />
                <input type="number" {...form.register("lateFeeUsd", { valueAsNumber: true })} placeholder="Late Fee" className="border p-2" />

                <label className="flex gap-2">
                    <input type="checkbox" {...form.register("available")} />
                    Available
                </label>

                <button className="px-4 py-2 bg-blue-600 text-white rounded">Save</button>
            </form>
        </div>
    );
}
