package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class KP2 implements Executor {
    public static final KP2 N;
    public static final /* synthetic */ KP2[] O;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, KP2] */
    static {
        ?? r0 = new Enum("INSTANCE", 0);
        N = r0;
        O = new KP2[]{r0};
    }

    public static KP2[] values() {
        return (KP2[]) O.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((ZH2) CP.u().O).post(runnable);
    }
}
