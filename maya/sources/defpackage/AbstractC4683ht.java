package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* renamed from: ht, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC4683ht {
    public static final AC a = new AC(-1, null, null, 0);
    public static final int b = AbstractC3539dJ2.e(32, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = AbstractC3539dJ2.e(ModuleDescriptor.MODULE_VERSION, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final R50 d = new R50("BUFFERED", 2);
    public static final R50 e = new R50("SHOULD_BUFFER", 2);
    public static final R50 f = new R50("S_RESUMING_BY_RCV", 2);
    public static final R50 g = new R50("RESUMING_BY_EB", 2);
    public static final R50 h = new R50("POISONED", 2);
    public static final R50 i = new R50("DONE_RCV", 2);
    public static final R50 j = new R50("INTERRUPTED_SEND", 2);
    public static final R50 k = new R50("INTERRUPTED_RCV", 2);
    public static final R50 l = new R50("CHANNEL_CLOSED", 2);
    public static final R50 m = new R50("SUSPEND", 2);
    public static final R50 n = new R50("SUSPEND_NO_WAITER", 2);
    public static final R50 o = new R50("FAILED", 2);
    public static final R50 p = new R50("NO_RECEIVE_RESULT", 2);
    public static final R50 q = new R50("CLOSE_HANDLER_CLOSED", 2);
    public static final R50 r = new R50("CLOSE_HANDLER_INVOKED", 2);
    public static final R50 s = new R50("NO_CLOSE_CAUSE", 2);

    public static final boolean a(InterfaceC1761Qy interfaceC1761Qy, Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        R50 t = interfaceC1761Qy.t(obj, interfaceC0543Ff0);
        if (t == null) {
            return false;
        }
        interfaceC1761Qy.K(t);
        return true;
    }
}
