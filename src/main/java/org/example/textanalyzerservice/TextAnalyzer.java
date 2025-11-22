package org.example.textanalyzerservice;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService
public interface TextAnalyzer {
    @WebMethod
    @WebResult(name = "wordCount")
    int countWords(@WebParam(name = "text") String text);

    @WebMethod
    @WebResult(name = "characterCount")
    int countCharacters(@WebParam(name = "text") String text);

    @WebMethod
    @WebResult(name = "phraseCount")
    int countPhrases(@WebParam(name = "text") String text);

    @WebMethod
    @WebResult(name = "occurrences")
    int countWordOccurrences(@WebParam(name = "text") String text, @WebParam(name = "word") String word);

    @WebMethod
    @WebResult(name = "mostUsedWord")
    String getMostUsedWord(@WebParam(name = "text") String text);

    @WebMethod
    @WebResult(name = "leastUsedWord")
    String getLeastUsedWord(@WebParam(name = "text") String text);

    @WebMethod
    @WebResult(name = "replacedText")
    String replaceWord(@WebParam(name = "text") String text,
                       @WebParam(name = "target") String target,
                       @WebParam(name = "replacement") String replacement);
}
