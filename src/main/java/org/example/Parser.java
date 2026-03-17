package org.example;

import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.exc.StreamReadException;

import java.io.File;
import java.io.IOException;

public abstract class Parser {
    public abstract Mission parse(File file) throws IOException;

    public static Mission RunParse(File file)
    {
        try //пробуем хмл
        {
            return new XMLParser().parse(file); //любой ретурн завершает выполнение метода
        }
        catch (StreamReadException _) //не пошло (нашли файл, но не смогли считать)
        {
            try //пробуем жсон
            {
                return new JSONParser().parse(file);
            }
            catch (StreamReadException _) //не пошло (нашли файл, но не смогли считать)
            {
                try //пробуем тхт
                {
                    return new TXTParser().parse(file); //Buffered reader из TXTParser обязывает отловить IOException (файл не найден)
                    //обрабатываем его общим исключением. Поскольку сначала пробуем парсить XML, если файла нет, попадаем в JacksonIOException
                    //который отлавливаем на 41 строке
                }

                catch (Exception _) { //не пошло (нашли файл, но не смогли считать)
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
