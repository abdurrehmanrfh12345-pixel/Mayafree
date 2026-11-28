package defpackage;

import java.io.Closeable;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* renamed from: Ur2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2152Ur2 extends DS {
    public C2360Wr2 Q;
    public Closeable R;
    public Closeable S;
    public RandomAccessFile T;
    public TG1 U;
    public TG1 V;
    public byte[] W;
    public Closeable X;
    public InputStream Y;
    public long Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ C2360Wr2 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2152Ur2(C2360Wr2 c2360Wr2, CS cs) {
        super(cs);
        this.b0 = c2360Wr2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.m(null, null, this);
    }
}
