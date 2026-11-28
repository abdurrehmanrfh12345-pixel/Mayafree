package defpackage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* renamed from: uH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7783uH1 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH);
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final C6534pH1 e;
    public static final C6534pH1 f;
    public static final C6534pH1 g;
    public static final C6534pH1 h;
    public static final C6534pH1 i;
    public static final C6534pH1 j;
    public static final C6534pH1 k;
    public static final C6534pH1 l;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        b = new C6534pH1("\\b\\d{1,2}\\s+(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)[a-z]*\\.?,?\\s+\\d{4}\\b|\\b\\d{1,2}[/.-]\\d{1,2}[/.-]\\d{2,4}\\b|\\b\\d{4}-\\d{2}-\\d{2}\\b", enumC6784qH1);
        c = new C6534pH1("\\b(aaj|aj|today|tonight|aaj\\s?raat)\\b", enumC6784qH1);
        d = new C6534pH1("\\b(kal|kl)\\b", enumC6784qH1);
        e = new C6534pH1("\\b(parso|parson|parsoon)\\b", enumC6784qH1);
        f = new C6534pH1("\\btomorrow\\b", enumC6784qH1);
        g = new C6534pH1("\\byesterday\\b", enumC6784qH1);
        h = new C6534pH1("\\b(abhi|filhaal|filhal|fil\\s?haal|currently|right\\s+now|aajkal|aaj\\s?kal|is\\s+waqt|these\\s+days|nowadays)\\b", enumC6784qH1);
        i = new C6534pH1("\\b(agle\\s+hafte|next\\s+week|agle\\s+week)\\b", enumC6784qH1);
        j = new C6534pH1("\\b(tha|thi|the|thay|gaya|gayi|gaye|gya|gyi|kiya|kia|kiye|hua|hui|huye|liya|liye|diya|diye|aaya|aayi|aya|mila|mili|dekha|dekhi|suna|was|were|went|did|had)\\b", enumC6784qH1);
        k = new C6534pH1("\\b(hoga|hogi|honge|jana|jaana|jayega|jayegi|jaenge|jayenge|karna|karenge|karega|karegi|aana|aayega|aayegi|aaenge|dilana|milna|milega|will|shall|going\\s+to|plan)\\b", enumC6784qH1);
        l = new C6534pH1("\\s*\\([^()]*\\b\\d{4}\\b[^()]*\\)\\s*$");
    }

    public static final C7533tH1 a(String str, String str2, LocalDate localDate, ZoneId zoneId) {
        return new C7533tH1(localDate.atStartOfDay(zoneId).toInstant().toEpochMilli(), AbstractC2628Zg2.l(str, " (", str2, ")"));
    }

    public static C7533tH1 b(String str, String str2, LocalDate localDate, ZoneId zoneId) {
        return a(str, AbstractC3830eU.j(str2, " = ", localDate.format(a)), localDate, zoneId);
    }
}
