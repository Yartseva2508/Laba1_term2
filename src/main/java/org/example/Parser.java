package org.example;

import java.io.File;
import java.io.IOException;

public abstract class Parser {
    public abstract Mission parse(File file) throws IOException;
}
