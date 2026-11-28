package defpackage;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* renamed from: vJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8041vJ1 {
    public static final DateTimeFormatter a;
    public static final DateTimeFormatter b;
    public static final DateTimeFormatter c;
    public static final DateTimeFormatter d;

    static {
        Locale locale = Locale.ENGLISH;
        a = DateTimeFormatter.ofPattern("dd-MM-yyyy", locale);
        b = DateTimeFormatter.ofPattern("hh:mm a", locale);
        c = DateTimeFormatter.ofPattern("EEEE", locale);
        d = DateTimeFormatter.ofPattern("MMMM yyyy", locale);
    }
}
