package org.example;

import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.exc.StreamReadException;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public abstract class Parser {
    public abstract Mission parse(File file) throws IOException;

    public static Mission RunParse(File file)
    {
        try
        {
            return new XMLParser().parse(file);
        }
        catch (StreamReadException e)
        {
            try {
                return new JSONParser().parse(file);
            }
            catch (StreamReadException _)
            {
                System.out.println("ФИГНЮ ВВЕЛИ!!!!!");
                System.exit(100);
                return new Mission();
            }
        }

        catch (JacksonIOException e)
        {
            System.out.println("НЕТ ФАЙЛА!!!!!");
            System.exit(200);
            return new Mission();
        }

        catch (Exception _)
        {return new Mission();}



//        catch (Exception _)
//        {
//            System.out.println("Вы предоставили сломанный файл. Программа завершает работу");
//        }
//        catch (Exception _)
//        {
//            return new TXTParser().parse(file);
//        }
    }
}
