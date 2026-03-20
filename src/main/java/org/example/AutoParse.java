package org.example;

import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.exc.StreamReadException;

import java.io.File;

public class AutoParse {
    public static Mission RunParse(File file)
    {
        try
        {
            return new XMLParser().parse(file);
        }
        catch (StreamReadException _)
        {
            try 
            {
                return new JSONParser().parse(file);
            }
            catch (StreamReadException _)
            {
                try 
                {
                    return new TXTParser().parse(file); 
                }

                catch (Exception _) {
                    System.out.println("Вы предоставили битый файл!");
                    System.exit(200);
                }
                return new Mission();
            }
        }

        catch (JacksonIOException e)
        {
            System.out.println("Нет такого файла!");
            System.exit(100);
            return new Mission();
        }
    }
}
