package org.example.serializable;

import java.io.Serializable;

// Serialization converts an object into a byte stream for storage or network transmission.
// Deserialization reconstructs the object from bytes.
// Implement Serializable and use ObjectOutputStream / ObjectInputStream

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private transient String password; // exclude from serialization
}
