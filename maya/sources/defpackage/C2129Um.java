package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Um, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2129Um {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C2129Um.class, "notCompletedCount$volatile");
    public final InterfaceC5592lW[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C2129Um(InterfaceC5592lW[] interfaceC5592lWArr) {
        this.a = interfaceC5592lWArr;
        this.notCompletedCount$volatile = interfaceC5592lWArr.length;
    }
}
