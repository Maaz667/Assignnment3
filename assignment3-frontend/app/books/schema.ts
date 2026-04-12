import { z } from "zod";

export const bookSchema = z.object({
    itemId: z.string().min(1, "ID is required"),
    isbn: z.string().min(1, "ISBN is required"),
    bookTitle: z.string().min(1, "Title is required"),
    pageCount: z.number().min(1, "Page count must be positive"),
    lateFeeUsd: z.number().min(0, "Late fee must be >= 0"),
    available: z.boolean(),
});

export type BookForm = z.infer<typeof bookSchema>;
