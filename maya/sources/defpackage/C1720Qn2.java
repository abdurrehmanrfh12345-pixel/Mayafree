package defpackage;

import android.speech.tts.TextToSpeech;

/* renamed from: Qn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1720Qn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ TextToSpeech S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1720Qn2(TextToSpeech textToSpeech, CS cs) {
        super(2, cs);
        this.S = textToSpeech;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1720Qn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1720Qn2 c1720Qn2 = new C1720Qn2(this.S, cs);
        c1720Qn2.R = obj;
        return c1720Qn2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        TextToSpeech textToSpeech = this.S;
        LX2.c(obj);
        try {
            new Integer(textToSpeech.stop());
        } catch (Throwable unused) {
        }
        try {
            textToSpeech.shutdown();
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
