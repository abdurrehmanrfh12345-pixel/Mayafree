package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class YY {
    public static final C6534pH1 a = new C6534pH1("[^\\p{L}\\p{N}\\p{M}]+");
    public static final Map b = CP0.f(new C1727Qp1("excel", Collections.singleton("xlsx")), new C1727Qp1("xlsx", Collections.singleton("xlsx")), new C1727Qp1("sheet", Collections.singleton("xlsx")), new C1727Qp1("spreadsheet", Collections.singleton("xlsx")), new C1727Qp1("word", Collections.singleton("docx")), new C1727Qp1("docx", Collections.singleton("docx")), new C1727Qp1("ppt", Collections.singleton("pptx")), new C1727Qp1("pptx", Collections.singleton("pptx")), new C1727Qp1("powerpoint", Collections.singleton("pptx")), new C1727Qp1("presentation", Collections.singleton("pptx")), new C1727Qp1("slides", Collections.singleton("pptx")), new C1727Qp1("slide", Collections.singleton("pptx")), new C1727Qp1("pdf", Collections.singleton("pdf")), new C1727Qp1("txt", Collections.singleton("txt")), new C1727Qp1("text", AbstractC7835uU1.h("txt", "csv")), new C1727Qp1("csv", Collections.singleton("csv")));
    public static final Set c = AbstractC7835uU1.h("wo", "woh", "vo", "voh", "wala", "wali", "wale", "vala", "vali", "vale", "ye", "yeh", "is", "us", "usi", "isi", "iss", "uss", "wahi", "vahi", "yahi", "same", "mera", "meri", "mere", "apna", "apni", "apne", "hamara", "hamari", "ka", "ki", "ke", "ko", "me", "mein", "mai", "se", "pe", "par", "jo", "aur", "and", "abhi", "just", "now", "last", "latest", "recent", "newest", "new", "naya", "nayi", "naye", "pichla", "pichli", "pichhla", "pichhli", "previous", "pehle", "pahle", "banaya", "banayi", "banaye", "bana", "banai", "made", "created", "make", "wrote", "likha", "likhi", "tumne", "tune", "maine", "you", "i", "the", "a", "an", "that", "this", "my", "of", "one", "document", "documents", "doc", "file", "files");
    public static final Map d = CP0.f(new C1727Qp1("resume", "resume"), new C1727Qp1("cv", "resume"), new C1727Qp1("biodata", "resume"), new C1727Qp1("rezume", "resume"));

    public static ArrayList a(String str) {
        List h = a.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
