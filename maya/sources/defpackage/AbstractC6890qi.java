package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: qi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6890qi {
    public static final C1737Qs a = new C1737Qs();

    public static final boolean a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder f = AbstractC8232w42.f(j, "size=", " offset=");
            f.append(j2);
            f.append(" byteCount=");
            f.append(j3);
            throw new ArrayIndexOutOfBoundsException(f.toString());
        }
    }

    public static int c(int i, int i2, String str, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String d(int i, TO to) {
        to.l(AndroidCompositionLocals_androidKt.a);
        return ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getResources().getString(i);
    }

    public static String e(L61 l61) {
        int ordinal = l61.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3 || ordinal == 4) {
                        return "Abhi koi gaana ya video chal hi nahi raha, isliye track badalne ko kuch nahi hai. Pehle play_song ya youtube_search_and_play se kuch chalao.";
                    }
                    if (ordinal != 5) {
                        throw new RuntimeException();
                    }
                }
            }
            return "Abhi kuch baj hi nahi raha — pause/band karne ko kuch nahi hai.";
        }
        return "Koi player active nahi hai jo resume ho sake — kuch chala NAHI. User ne gaane ka naam liya ho to play_song se chalao; sirf 'gaana chalao/bajao' kaha ho to play_favorite_song.";
    }

    public static long f(int i, String str) {
        int c = c(0, i, str, false);
        Matcher matcher = LS.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (c < i) {
            int c2 = c(c + 1, i, str, true);
            matcher.region(c, c2);
            if (i3 == -1 && matcher.usePattern(LS.m).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
                i6 = Integer.parseInt(matcher.group(2));
                i7 = Integer.parseInt(matcher.group(3));
            } else if (i4 == -1 && matcher.usePattern(LS.l).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
            } else {
                if (i5 == -1) {
                    Pattern pattern = LS.k;
                    if (matcher.usePattern(pattern).matches()) {
                        i5 = AbstractC1564Pa2.L(pattern.pattern(), matcher.group(1).toLowerCase(Locale.US), 0, false, 6) / 4;
                    }
                }
                if (i2 == -1 && matcher.usePattern(LS.j).matches()) {
                    i2 = Integer.parseInt(matcher.group(1));
                }
            }
            c = c(c2 + 1, i, str, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i5 == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i4 || i4 >= 32) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i6 < 0 || i6 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i7 < 0 || i7 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC1013Js2.e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static CP2 g(L61 l61, boolean z, boolean z2) {
        int ordinal = l61.ordinal();
        if (ordinal == 0) {
            return z2 ? new CP2("Chala diya ▶") : new CP2(e(L61.N));
        }
        if (ordinal == 1) {
            return !z2 ? new CP2("Pause kar diya ⏸") : new CP2("Pause ka key bheja, par player abhi bhi baj raha hai — app ne shayad maana nahi. Dobara bolo ya app me pause karo.");
        }
        if (ordinal == 2) {
            return (!z || z2) ? (z || !z2) ? z ? new CP2("Play/pause bheja, par player abhi bhi baj raha hai — pause hua ya nahi, pakka nahi. Chahiye to action='pause' ke saath dobara bolo.") : new CP2(e(L61.P)) : new CP2("Chala diya ▶") : new CP2("Pause kar diya ⏸");
        }
        if (ordinal == 3) {
            return z2 ? new CP2("Agla track laga diya ⏭") : new CP2("Next ka key bheja, par ab kuch baj nahi raha — player ne shayad list khatam kar di.");
        }
        if (ordinal == 4) {
            return z2 ? new CP2("Pichhla track laga diya ⏮") : new CP2("Previous ka key bheja, par ab kuch baj nahi raha.");
        }
        if (ordinal == 5) {
            return !z2 ? new CP2("Band kar diya ⏹") : new CP2("Stop ka key bheja, par player abhi bhi baj raha hai. Dobara bolo ya app me band karo.");
        }
        throw new RuntimeException();
    }
}
