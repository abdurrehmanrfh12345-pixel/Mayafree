package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class BD1 {
    public static final BD1 a = new Object();
    public static volatile C8517xD1 b = new C8517xD1(EnumC8267wD1.N, 0, 0);
    public static final AtomicInteger c = new AtomicInteger(0);

    public static String b(EnumC8767yD1 enumC8767yD1, String str) {
        int ordinal = enumC8767yD1.ordinal();
        if (ordinal == 0) {
            return "Screen share chalu ho gaya — user ne 'Start now' daba diya, ab screen dikh rahi hai.";
        }
        if (ordinal == 1) {
            return "User ne screen share ki permission nahi di (dialog band kar diya ya Cancel dabaya), isliye screen NAHI dikh rahi. User ko ek line me batao: \"Theek hai, screen nahi dekh rahi; dikhana ho to bolna.\" Dobara tabhi maango jab wo khud bolein.";
        }
        if (ordinal == 2) {
            return "Screen dekhne ki permission wala dialog phone ne screen pe aane hi nahi diya, isliye screen share NAHI hua. User ko ek line me bolo: \"Maya app ek baar khol ke phir 'screen dekho' bolo.\"".concat(str);
        }
        if (ordinal == 3) {
            return "User ne permission de di, par screen capture shuru nahi ho paya — screen NAHI dikh rahi. User ko ek line me batao aur ek baar dobara 'screen dekho' bolne ko kaho.";
        }
        if (ordinal == 4) {
            return "Permission ka dialog abhi bhi khula hai — user ne 'Start now' nahi dabaya, isliye screen abhi NAHI dikh rahi. User ko ek line me bolo: \"Screen pe 'Start now' daba do.\" Dabate hi screen dikhne lagegi.";
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006d A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:11:0x002f, B:14:0x0052, B:16:0x006d, B:18:0x00bb, B:27:0x0070, B:29:0x0076, B:30:0x0079, B:33:0x0081, B:35:0x0086, B:37:0x008f, B:39:0x0094, B:41:0x009a, B:44:0x00a3), top: B:10:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bb A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:11:0x002f, B:14:0x0052, B:16:0x006d, B:18:0x00bb, B:27:0x0070, B:29:0x0076, B:30:0x0079, B:33:0x0081, B:35:0x0086, B:37:0x008f, B:39:0x0094, B:41:0x009a, B:44:0x00a3), top: B:10:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:11:0x002f, B:14:0x0052, B:16:0x006d, B:18:0x00bb, B:27:0x0070, B:29:0x0076, B:30:0x0079, B:33:0x0081, B:35:0x0086, B:37:0x008f, B:39:0x0094, B:41:0x009a, B:44:0x00a3), top: B:10:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r6v13, types: [Ef0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum a(C5776mF1 c5776mF1, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C9017zD1 c9017zD1;
        BD1 bd1;
        EnumC7579tT enumC7579tT;
        int i;
        C5776mF1 c5776mF12;
        C9017zD1 c9017zD12;
        BD1 bd12;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        boolean booleanValue;
        EnumC8767yD1 enumC8767yD1;
        if (cs instanceof C9017zD1) {
            c9017zD1 = (C9017zD1) cs;
            int i2 = c9017zD1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9017zD1.V = i2 - Integer.MIN_VALUE;
                bd1 = this;
                Object obj = c9017zD1.T;
                enumC7579tT = EnumC7579tT.N;
                i = c9017zD1.V;
                if (i != 0) {
                    LX2.c(obj);
                    c.incrementAndGet();
                    c5776mF12 = c5776mF1;
                    c9017zD12 = c9017zD1;
                    bd12 = bd1;
                    interfaceC0439Ef02 = interfaceC0439Ef0;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef03 = c9017zD1.S;
                    ?? r6 = c9017zD1.R;
                    bd12 = c9017zD1.Q;
                    try {
                        LX2.c(obj);
                        c5776mF12 = r6;
                        c9017zD12 = c9017zD1;
                        interfaceC0439Ef02 = interfaceC0439Ef03;
                    } finally {
                        c.decrementAndGet();
                    }
                }
                do {
                    C8517xD1 c8517xD1 = b;
                    booleanValue = ((Boolean) c5776mF12.a()).booleanValue();
                    long longValue = ((Number) interfaceC0439Ef02.a()).longValue();
                    bd12.getClass();
                    if (booleanValue) {
                        EnumC8267wD1 enumC8267wD1 = EnumC8267wD1.R;
                        EnumC8267wD1 enumC8267wD12 = c8517xD1.a;
                        if (enumC8267wD12 == enumC8267wD1) {
                            enumC8767yD1 = EnumC8767yD1.O;
                        } else {
                            EnumC8267wD1 enumC8267wD13 = EnumC8267wD1.S;
                            EnumC8767yD1 enumC8767yD12 = EnumC8767yD1.P;
                            if (enumC8267wD12 != enumC8267wD13) {
                                if (enumC8267wD12 == EnumC8267wD1.Q) {
                                    if (longValue - c8517xD1.c >= 5000) {
                                        enumC8767yD1 = EnumC8767yD1.Q;
                                    }
                                    enumC8767yD1 = null;
                                } else {
                                    EnumC8267wD1 enumC8267wD14 = EnumC8267wD1.O;
                                    long j = c8517xD1.b;
                                    if (enumC8267wD12 != enumC8267wD14 || longValue - j < 4000) {
                                        EnumC8267wD1 enumC8267wD15 = EnumC8267wD1.N;
                                        EnumC8767yD1 enumC8767yD13 = EnumC8767yD1.R;
                                        if (enumC8267wD12 == enumC8267wD15 || longValue - j >= 30000) {
                                            enumC8767yD1 = enumC8767yD13;
                                        }
                                        enumC8767yD1 = null;
                                    }
                                }
                            }
                            enumC8767yD1 = enumC8767yD12;
                        }
                    } else {
                        enumC8767yD1 = EnumC8767yD1.N;
                    }
                    if (enumC8767yD1 == null) {
                        return enumC8767yD1;
                    }
                    c9017zD12.Q = bd12;
                    c9017zD12.R = c5776mF12;
                    c9017zD12.S = interfaceC0439Ef02;
                    c9017zD12.V = 1;
                } while (AbstractC4040fJ2.d(200L, c9017zD12) != enumC7579tT);
                return enumC7579tT;
            }
        }
        bd1 = this;
        c9017zD1 = new C9017zD1(bd1, cs);
        Object obj2 = c9017zD1.T;
        enumC7579tT = EnumC7579tT.N;
        i = c9017zD1.V;
        if (i != 0) {
        }
        do {
            C8517xD1 c8517xD12 = b;
            booleanValue = ((Boolean) c5776mF12.a()).booleanValue();
            long longValue2 = ((Number) interfaceC0439Ef02.a()).longValue();
            bd12.getClass();
            if (booleanValue) {
            }
            if (enumC8767yD1 == null) {
            }
        } while (AbstractC4040fJ2.d(200L, c9017zD12) != enumC7579tT);
        return enumC7579tT;
    }

    public final synchronized void c(long j, EnumC8267wD1 enumC8267wD1, EnumC8267wD1... enumC8267wD1Arr) {
        C8517xD1 c8517xD1 = b;
        if (AbstractC6140ni.f(enumC8267wD1Arr, c8517xD1.a)) {
            b = new C8517xD1(enumC8267wD1, c8517xD1.b, j);
        }
    }
}
