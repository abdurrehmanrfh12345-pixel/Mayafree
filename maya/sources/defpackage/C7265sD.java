package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: sD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7265sD extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int[] O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC0216Cb1 T;
    public final /* synthetic */ C0428Ec1 U;
    public final /* synthetic */ List V;
    public final /* synthetic */ Map W;
    public final /* synthetic */ int X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC0543Ff0 Z;
    public final /* synthetic */ InterfaceC0543Ff0 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7265sD(int[] iArr, boolean z, List list, int i, int i2, InterfaceC0216Cb1 interfaceC0216Cb1, C0428Ec1 c0428Ec1, List list2, Map map, int i3, String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, int i4, int i5, int i6) {
        super(2);
        this.O = iArr;
        this.P = z;
        this.Q = list;
        this.R = i;
        this.S = i2;
        this.T = interfaceC0216Cb1;
        this.U = c0428Ec1;
        this.V = list2;
        this.W = map;
        this.X = i3;
        this.Y = str;
        this.Z = interfaceC0543Ff0;
        this.a0 = interfaceC0543Ff02;
        this.b0 = i4;
        this.c0 = i5;
        this.d0 = i6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.b0 | 1);
        int h2 = LU2.h(this.c0);
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.Z;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.a0;
        AbstractC7515tD.a(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC0543Ff0, interfaceC0543Ff02, (TO) obj, h, h2, this.d0);
        return C0589Fq2.a;
    }
}
