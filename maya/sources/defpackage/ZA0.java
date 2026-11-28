package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class ZA0 {
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final /* synthetic */ int n = 0;
    public final long a;

    static {
        AbstractC7102rY2.a(0);
        AbstractC7102rY2.a(1);
        AbstractC7102rY2.a(2);
        AbstractC7102rY2.a(3);
        b = AbstractC7102rY2.a(4);
        AbstractC3637di0.m(259, 260, 261, 262, 263);
        AbstractC3637di0.m(280, 281, 282, 283, 5);
        AbstractC7102rY2.a(6);
        c = AbstractC7102rY2.a(19);
        d = AbstractC7102rY2.a(20);
        e = AbstractC7102rY2.a(21);
        f = AbstractC7102rY2.a(22);
        g = AbstractC7102rY2.a(23);
        AbstractC3637di0.m(268, 269, 270, 271, 24);
        AbstractC3637di0.m(25, 26, 27, 28, 7);
        AbstractC3637di0.m(8, 9, 10, 11, 12);
        AbstractC3637di0.m(13, 14, 15, 16, 81);
        AbstractC3637di0.m(69, 17, 70, 18, 29);
        AbstractC3637di0.m(30, 31, 32, 33, 34);
        AbstractC3637di0.m(35, 36, 37, 38, 39);
        AbstractC3637di0.m(40, 41, 42, 43, 44);
        AbstractC3637di0.m(45, 46, 47, 48, 49);
        AbstractC3637di0.m(50, 51, 52, 53, 54);
        AbstractC3637di0.m(55, 56, 57, 58, 59);
        AbstractC7102rY2.a(60);
        h = AbstractC7102rY2.a(61);
        AbstractC7102rY2.a(62);
        AbstractC7102rY2.a(63);
        AbstractC7102rY2.a(64);
        AbstractC7102rY2.a(65);
        i = AbstractC7102rY2.a(66);
        AbstractC7102rY2.a(67);
        AbstractC7102rY2.a(112);
        j = AbstractC7102rY2.a(111);
        AbstractC3637di0.m(113, 114, 115, 116, 117);
        AbstractC3637di0.m(118, 119, 120, 121, 122);
        AbstractC3637di0.m(123, 124, 277, 278, 279);
        AbstractC3637di0.m(68, 71, 72, 76, 73);
        AbstractC3637di0.m(74, 75, 77, 78, 79);
        AbstractC7102rY2.a(80);
        AbstractC7102rY2.a(82);
        AbstractC7102rY2.a(83);
        AbstractC7102rY2.a(84);
        k = AbstractC7102rY2.a(92);
        l = AbstractC7102rY2.a(93);
        AbstractC3637di0.m(94, 95, 96, 97, 98);
        AbstractC3637di0.m(99, 100, 101, 102, 103);
        AbstractC3637di0.m(104, 105, 106, 107, 108);
        AbstractC3637di0.m(109, 110, 188, 189, 190);
        AbstractC3637di0.m(191, 192, 193, 194, 195);
        AbstractC3637di0.m(196, 197, 198, 199, 200);
        AbstractC3637di0.m(201, 202, 203, 125, 131);
        AbstractC3637di0.m(132, 133, 134, 135, 136);
        AbstractC3637di0.m(137, 138, 139, 140, 141);
        AbstractC3637di0.m(142, 143, 144, 145, 146);
        AbstractC3637di0.m(147, 148, 149, 150, 151);
        AbstractC3637di0.m(152, 153, 154, 155, 156);
        AbstractC7102rY2.a(157);
        AbstractC7102rY2.a(158);
        AbstractC7102rY2.a(159);
        m = AbstractC7102rY2.a(160);
        AbstractC3637di0.m(161, 162, 163, 126, 127);
        AbstractC3637di0.m(85, 86, 130, 87, 88);
        AbstractC3637di0.m(89, 90, 128, 222, 129);
        AbstractC3637di0.m(226, 272, 273, 274, 275);
        AbstractC3637di0.m(91, 164, 165, 166, 167);
        AbstractC3637di0.m(168, 169, 170, 171, 172);
        AbstractC3637di0.m(173, 174, 175, 176, 177);
        AbstractC3637di0.m(178, 179, 180, 181, 182);
        AbstractC3637di0.m(183, 184, 185, 186, 187);
        AbstractC3637di0.m(204, 205, 206, 207, 208);
        AbstractC3637di0.m(209, 210, 211, 212, 213);
        AbstractC3637di0.m(214, 215, 216, 217, 218);
        AbstractC3637di0.m(219, 220, 221, 223, 224);
        AbstractC3637di0.m(276, 225, 229, 230, 231);
        AbstractC3637di0.m(232, 233, 234, 235, 236);
        AbstractC3637di0.m(237, 238, 239, 240, 241);
        AbstractC3637di0.m(242, 243, 244, 245, 246);
        AbstractC3637di0.m(247, 248, 249, 250, 251);
        AbstractC3637di0.m(252, 253, 254, 255, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        AbstractC3637di0.m(257, 258, 264, 265, 266);
        AbstractC3637di0.m(267, 284, 285, 286, 287);
        AbstractC7102rY2.a(288);
    }

    public /* synthetic */ ZA0(long j2) {
        this.a = j2;
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ZA0) {
            return this.a == ((ZA0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Key code: " + this.a;
    }
}
