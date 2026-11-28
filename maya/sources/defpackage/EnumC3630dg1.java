package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3630dg1 {
    public static final SparseArray N;
    public static final /* synthetic */ EnumC3630dg1[] O;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3630dg1 EF15;

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, java.lang.Object, dg1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Enum, java.lang.Object, dg1] */
    static {
        ?? r15 = new Enum("MOBILE", 0);
        ?? r13 = new Enum("WIFI", 1);
        ?? r11 = new Enum("MOBILE_MMS", 2);
        ?? r9 = new Enum("MOBILE_SUPL", 3);
        ?? r7 = new Enum("MOBILE_DUN", 4);
        ?? r5 = new Enum("MOBILE_HIPRI", 5);
        ?? r3 = new Enum("WIMAX", 6);
        ?? r1 = new Enum("BLUETOOTH", 7);
        ?? r0 = new Enum("DUMMY", 8);
        ?? r2 = new Enum("ETHERNET", 9);
        ?? r4 = new Enum("MOBILE_FOTA", 10);
        ?? r6 = new Enum("MOBILE_IMS", 11);
        ?? r8 = new Enum("MOBILE_CBS", 12);
        ?? r10 = new Enum("WIFI_P2P", 13);
        ?? r12 = new Enum("MOBILE_IA", 14);
        ?? r14 = new Enum("MOBILE_EMERGENCY", 15);
        ?? r102 = new Enum("PROXY", 16);
        ?? r122 = new Enum("VPN", 17);
        ?? r142 = new Enum("NONE", 18);
        O = new EnumC3630dg1[]{r15, r13, r11, r9, r7, r5, r3, r1, r0, r2, r4, r6, r8, r10, r12, r14, r102, r122, r142};
        SparseArray sparseArray = new SparseArray();
        N = sparseArray;
        sparseArray.put(0, r15);
        sparseArray.put(1, r13);
        sparseArray.put(2, r11);
        sparseArray.put(3, r9);
        sparseArray.put(4, r7);
        sparseArray.put(5, r5);
        sparseArray.put(6, r3);
        sparseArray.put(7, r1);
        sparseArray.put(8, r0);
        sparseArray.put(9, r2);
        sparseArray.put(10, r4);
        sparseArray.put(11, r6);
        sparseArray.put(12, r8);
        sparseArray.put(13, r10);
        sparseArray.put(14, r12);
        sparseArray.put(15, r14);
        sparseArray.put(16, r102);
        sparseArray.put(17, r122);
        sparseArray.put(-1, r142);
    }

    public static EnumC3630dg1 valueOf(String str) {
        return (EnumC3630dg1) Enum.valueOf(EnumC3630dg1.class, str);
    }

    public static EnumC3630dg1[] values() {
        return (EnumC3630dg1[]) O.clone();
    }
}
