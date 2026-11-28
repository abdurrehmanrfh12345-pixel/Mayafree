package defpackage;

import java.io.File;
import java.util.LinkedHashMap;

/* renamed from: j92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5002j92 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public String S;
    public String T;
    public String U;
    public Object V;
    public Y72 W;
    public long X;
    public int Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ Y72 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5002j92(String str, String str2, String str3, String str4, Y72 y72, CS cs) {
        super(2, cs);
        this.Z = str;
        this.a0 = str2;
        this.b0 = str3;
        this.c0 = str4;
        this.d0 = y72;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5002j92) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5002j92(this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00da A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:10:0x00cd, B:12:0x00da, B:13:0x01ab, B:14:0x01ad, B:17:0x01b4, B:24:0x01bf, B:25:0x01c0, B:26:0x011b, B:28:0x011f, B:31:0x0152, B:32:0x0183, B:34:0x0188, B:16:0x01ae), top: B:9:0x00cd, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011b A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:10:0x00cd, B:12:0x00da, B:13:0x01ab, B:14:0x01ad, B:17:0x01b4, B:24:0x01bf, B:25:0x01c0, B:26:0x011b, B:28:0x011f, B:31:0x0152, B:32:0x0183, B:34:0x0188, B:16:0x01ae), top: B:9:0x00cd, inners: #3 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC3872ee1 interfaceC3872ee1;
        String str;
        String str2;
        Y72 y72;
        String str3;
        String str4;
        String str5;
        Object a;
        String str6;
        long j;
        InterfaceC3872ee1 interfaceC3872ee12;
        Object c3996f82;
        Object obj2;
        String str7;
        LinkedHashMap linkedHashMap;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.Y;
        try {
            if (i == 0) {
                LX2.c(obj);
                C4625he1 c4625he1 = C7752u92.h;
                String str8 = this.Z;
                str = this.a0;
                str2 = this.b0;
                String str9 = this.c0;
                Y72 y722 = this.d0;
                this.R = c4625he1;
                this.S = str8;
                this.T = str;
                this.U = str2;
                this.V = str9;
                this.W = y722;
                this.Y = 1;
                if (c4625he1.d(this, null) == enumC7579tT) {
                    return enumC7579tT;
                }
                y72 = y722;
                str3 = str9;
                interfaceC3872ee1 = c4625he1;
                str4 = str8;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.X;
                    y72 = (Y72) this.V;
                    str5 = this.U;
                    String str10 = this.T;
                    String str11 = this.S;
                    InterfaceC3872ee1 interfaceC3872ee13 = this.R;
                    LX2.c(obj);
                    interfaceC3872ee12 = interfaceC3872ee13;
                    str6 = str11;
                    str2 = str10;
                    a = obj;
                    try {
                        obj2 = (AbstractC4247g82) a;
                        long currentTimeMillis = System.currentTimeMillis() - j;
                        if (!(obj2 instanceof C3495d82)) {
                            y72.c(str5, str6, str2, (C3495d82) obj2);
                            File file = W5.a;
                            W5.c("TTS ok via " + str6 + " in " + currentTimeMillis + "ms (" + (((((C3495d82) obj2).a.length / 2) * 1000) / ((C3495d82) obj2).b) + "ms of audio)");
                            str7 = str5;
                        } else if (obj2 instanceof C3745e82) {
                            C6772qE1 c = AbstractC5587lU2.c(((C3745e82) obj2).b);
                            str7 = str5;
                            C7752u92.c.put(str6, new Long(System.currentTimeMillis() + c.a));
                            File file2 = W5.a;
                            String str12 = ((C3745e82) obj2).a;
                            String d = AbstractC5587lU2.d(((C3745e82) obj2).b);
                            if (d.length() == 0) {
                                d = "no quota id";
                            }
                            W5.c("TTS limited after " + currentTimeMillis + "ms (" + str12 + " " + ((Object) d) + ") — device voice for " + (c.a / 1000) + "s");
                        } else {
                            str7 = str5;
                            if (obj2 instanceof C3996f82) {
                                File file3 = W5.a;
                                W5.c("TTS unavailable after " + currentTimeMillis + "ms (" + ((C3996f82) obj2).a + ")");
                            }
                        }
                        linkedHashMap = C7752u92.g;
                        synchronized (linkedHashMap) {
                        }
                        c3996f82 = obj2;
                        interfaceC3872ee1 = interfaceC3872ee12;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return c3996f82;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC3872ee1 = interfaceC3872ee12;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        throw th;
                    }
                }
                Y72 y723 = this.W;
                String str13 = (String) this.V;
                String str14 = this.U;
                str = this.T;
                String str15 = this.S;
                interfaceC3872ee1 = this.R;
                LX2.c(obj);
                str3 = str13;
                y72 = y723;
                str4 = str15;
                str2 = str14;
            }
            str5 = str3;
            C7752u92 c7752u92 = C7752u92.a;
            if (C7752u92.e(str4)) {
                LinkedHashMap linkedHashMap2 = C7752u92.g;
                synchronized (linkedHashMap2) {
                }
                c3996f82 = new C3996f82("still limited");
                ((C4625he1) interfaceC3872ee1).f(null);
                return c3996f82;
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            InterfaceC4498h82 c3528dH = TX2.b(str4, "cloud-tts") ? new C3528dH(str, str2) : new C0447Eh0(str, str2);
            this.R = interfaceC3872ee1;
            this.S = str4;
            this.T = str2;
            this.U = str5;
            this.V = y72;
            this.W = null;
            this.X = currentTimeMillis2;
            this.Y = 2;
            a = c3528dH.a(str5, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
            InterfaceC3872ee1 interfaceC3872ee14 = interfaceC3872ee1;
            str6 = str4;
            j = currentTimeMillis2;
            interfaceC3872ee12 = interfaceC3872ee14;
            obj2 = (AbstractC4247g82) a;
            long currentTimeMillis3 = System.currentTimeMillis() - j;
            if (!(obj2 instanceof C3495d82)) {
            }
            linkedHashMap = C7752u92.g;
            synchronized (linkedHashMap) {
            }
        } catch (Throwable th2) {
            th = th2;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
    }
}
