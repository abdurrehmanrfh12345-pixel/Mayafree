package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: aE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2766aE1 {
    public static final EnumC2766aE1 N;
    public static final /* synthetic */ EnumC2766aE1[] O;

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Enum, java.lang.Object, aE1] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Enum, java.lang.Object, aE1] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Enum, java.lang.Object, aE1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, java.lang.Object, aE1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Enum, java.lang.Object, aE1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Enum, java.lang.Object, aE1] */
    static {
        ?? r6 = new Enum("DEFAULT", 0);
        N = r6;
        ?? r8 = new Enum("UNMETERED_ONLY", 1);
        ?? r10 = new Enum("UNMETERED_OR_DAILY", 2);
        ?? r12 = new Enum("FAST_IF_RADIO_AWAKE", 3);
        ?? r14 = new Enum("NEVER", 4);
        ?? r5 = new Enum("UNRECOGNIZED", 5);
        O = new EnumC2766aE1[]{r6, r8, r10, r12, r14, r5};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r6);
        sparseArray.put(1, r8);
        sparseArray.put(2, r10);
        sparseArray.put(3, r12);
        sparseArray.put(4, r14);
        sparseArray.put(-1, r5);
    }

    public static EnumC2766aE1 valueOf(String str) {
        return (EnumC2766aE1) Enum.valueOf(EnumC2766aE1.class, str);
    }

    public static EnumC2766aE1[] values() {
        return (EnumC2766aE1[]) O.clone();
    }
}
