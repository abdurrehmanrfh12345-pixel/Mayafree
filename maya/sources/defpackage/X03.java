package defpackage;

import android.text.Spanned;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.text.BreakIterator;

/* loaded from: classes.dex */
public abstract class X03 {
    public static final void a(C8575xS c8575xS) {
        c8575xS.a.setValue(C7825uS.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.b() == 1) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(int i, String str) {
        C4976j30 c4976j30;
        int i2;
        Integer num = null;
        if (C4976j30.c()) {
            c4976j30 = C4976j30.a();
        }
        c4976j30 = null;
        if (c4976j30 != null) {
            C4526hF2 c4526hF2 = c4976j30.e.b;
            c4526hF2.getClass();
            if (i < 0 || i >= str.length()) {
                i2 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    C2248Vp2[] c2248Vp2Arr = (C2248Vp2[]) spanned.getSpans(i, i + 1, C2248Vp2.class);
                    if (c2248Vp2Arr.length > 0) {
                        i2 = spanned.getSpanEnd(c2248Vp2Arr[0]);
                    }
                }
                i2 = ((C7476t30) c4526hF2.H(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Reader.READ_DONE, true, new C7476t30(i))).P;
            }
            Integer valueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.b() == 1) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(int i, String str) {
        C4976j30 c4976j30;
        int i2;
        Integer num = null;
        if (C4976j30.c()) {
            c4976j30 = C4976j30.a();
        }
        c4976j30 = null;
        if (c4976j30 != null) {
            int max = Math.max(0, i - 1);
            C4526hF2 c4526hF2 = c4976j30.e.b;
            c4526hF2.getClass();
            if (max < 0 || max >= str.length()) {
                i2 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    C2248Vp2[] c2248Vp2Arr = (C2248Vp2[]) spanned.getSpans(max, max + 1, C2248Vp2.class);
                    if (c2248Vp2Arr.length > 0) {
                        i2 = spanned.getSpanStart(c2248Vp2Arr[0]);
                    }
                }
                i2 = ((C7476t30) c4526hF2.H(str, Math.max(0, max - 16), Math.min(str.length(), max + 16), Reader.READ_DONE, true, new C7476t30(max))).O;
            }
            Integer valueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }
}
