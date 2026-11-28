package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.Locale;

/* renamed from: Ql0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1710Ql0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2022Tl0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1710Ql0(C2022Tl0 c2022Tl0, int i) {
        super(2);
        this.O = i;
        this.P = c2022Tl0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String str;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i = 0;
        C2022Tl0 c2022Tl0 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    ZK zk = c2022Tl0.d;
                    if (zk != null) {
                        C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.v0);
                        AbstractC5426kr.a(BX2.c(AbstractC0443Eg0.w0, C0651Gg0.m, a.b(d.l(C9113zb1.b, AbstractC0443Eg0.u0), zk.a, b), b), to, 0);
                    }
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    String str2 = c2022Tl0.a;
                    while (true) {
                        if (i < str2.length()) {
                            int codePointAt = str2.codePointAt(i);
                            if (Character.isLetterOrDigit(codePointAt)) {
                                str = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                            } else {
                                i += Character.charCount(codePointAt);
                            }
                        } else {
                            str = "?";
                        }
                    }
                    String str3 = str;
                    AbstractC4331gT2.b(str3, c2022Tl0.c, C0651Gg0.m, EnumC1290Mk0.U, null, null, to2, 3072, 48);
                }
                return c0589Fq2;
        }
    }
}
