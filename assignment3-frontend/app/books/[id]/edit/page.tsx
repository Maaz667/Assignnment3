"use client";

import { useEffect } from "react";
import { useForm } from "react-hook-form";
import { zodResolver } from "@hookform/resolvers/zod";
import { bookSchema, BookForm } from "../../schema";
import { useRouter } from "next/navigation";

export default function EditBook({ params }: { params: { id: string } }) {
    const router = useRouter();

    const form = useForm<BookForm>({
        resolver: zodResolver(bookSchema),
    });

    useEffect(() => {
        fetch(`http://localhost:8080/api/books/${params.id}`)
            .then((res) => res.json())
            .then((data) => form.reset(data));
    }, [params.id]);

    const onSubmit = async (data: BookForm) => {
        await fetch(`http://localhost:8080/api/books/${params.id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(data),
        });

        router.push("/");
    };

    return (
        <div className="p-10">
            <h1 className="text-2xl font-bold mb-4">Edit Book</h1>

            <form onSubmit={form.handleSubmit(onSubmit)} className="flex flex-col gap-4">
                <input {...form.register("itemId")} placeholder="Item ID" className="border p-2" />
                <input {...form.register("isbn")} placeholder="ISBN" className="border p-2" />
                <input {...form.register("bookTitle")} placeholder="Title" className="border p-2" />
                <input type="number" {...form.register("pageCount", { valueAsNumber: true })} placeholder="Page Count" className="border p-2" />
                <input type="number" {...form.register("lateFeeUsd", { valueAsNumber: true })} placeholder="Late Fee" className="border p-2" />

                <label className="flex gap-2">
                    <input type="checkbox" {...form.register("available")} />
                    Available
                </label>Z

                <button className="px-4 py-2 bg-blue-600 text-white rounded">Update</button>
            </form>
        </div>
    );
}
