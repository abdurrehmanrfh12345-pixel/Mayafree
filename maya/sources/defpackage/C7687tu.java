package defpackage;

import android.speech.SpeechRecognizer;

/* renamed from: tu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7687tu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0082Au R;
    public final /* synthetic */ InterfaceC0543Ff0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7687tu(C0082Au c0082Au, C6343oW0 c6343oW0, CS cs) {
        super(2, cs);
        this.R = c0082Au;
        this.S = c6343oW0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7687tu c7687tu = (C7687tu) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7687tu.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7687tu(this.R, (C6343oW0) this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0082Au c0082Au = this.R;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.S;
        if (SpeechRecognizer.isRecognitionAvailable(c0082Au.a)) {
            c0082Au.h = false;
            c0082Au.i = 0;
            c0082Au.j = false;
            c0082Au.k = interfaceC0543Ff0;
            c0082Au.b.postDelayed(c0082Au.v, 700L);
            c0082Au.b.postDelayed(c0082Au.w, 28700L);
        } else {
            c0082Au.e();
            interfaceC0543Ff0.l(EnumC6938qu.P);
        }
        return C0589Fq2.a;
    }
}
