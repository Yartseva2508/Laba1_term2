package org.example;

import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.exc.StreamReadException;

import java.io.File;
import java.io.IOException;

public abstract class Parser {
    public abstract Mission parse(File file) throws IOException;
}
