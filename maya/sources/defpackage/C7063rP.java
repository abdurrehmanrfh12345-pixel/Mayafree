package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: rP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7063rP {
    public final ExecutorService a = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC7563tP(false));
    public final ExecutorService b = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC7563tP(true));
    public final C0555Fi0 c = new Object();
    public final C7526tF2 d = new Object();
    public final C7363sb1 e = C7363sb1.m0;
    public final C4804iM1 f = new C4804iM1(21);
    public final int g = Reader.READ_DONE;
    public final int i = 20;
    public final int h = 8;
}
