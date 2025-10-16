# 🎵 Playlist Saver

## 🧩 Description

A simple **Java console application** that allows users to create, view, and save a music playlist using **object serialization**.  
It demonstrates how to store Java objects (songs) into a file and retrieve them later through **serialization** and **deserialization**.  
The program loads the last saved playlist on startup and lets users add more songs to it.

---

## 💡 Concepts Used

- `ObjectOutputStream` and `ObjectInputStream` for serialization and deserialization
- `ArrayList<Song>` for storing multiple Song objects
- `Serializable` interface for making the `Song` class serializable
- File handling with `playlist.ser` as the serialized data file
- `try-with-resources` for automatic resource management
- Basic console input using `Scanner`

---

## ⚙️ Features

✅ Create and manage a playlist of songs  
✅ Each song contains a **title**, **artist**, and **duration**  
✅ Serialize the entire playlist to a file (`playlist.ser`)  
✅ Automatically load the last saved playlist on startup  
✅ Prevents data loss between program runs  
✅ Simple, menu-driven console interface  
✅ Demonstrates Java object serialization in a practical project

---

## 🧑‍💻 Developed By

**Name:** Sajid Hussain  
**Project:** 🎵 Playlist Saver  
**Language:** ☕ Java  
**Date:** 16 October 2025
