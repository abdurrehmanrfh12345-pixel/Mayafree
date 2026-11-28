package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class B50 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public W82 S;
    public List T;
    public Iterator U;
    public EnumC6640pi V;
    public boolean W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ List a0;
    public final /* synthetic */ C50 b0;
    public final /* synthetic */ long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B50(ArrayList arrayList, C50 c50, long j, CS cs) {
        super(2, cs);
        this.a0 = arrayList;
        this.b0 = c50;
        this.c0 = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((B50) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        B50 b50 = new B50((ArrayList) this.a0, this.b0, this.c0, cs);
        b50.Z = obj;
        return b50;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0206  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0131 -> B:7:0x015a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01b2 -> B:6:0x01ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x021c -> B:10:0x00c3). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        boolean z;
        boolean booleanValue;
        Object rk12;
        int i;
        Iterator it;
        EnumC6640pi enumC6640pi;
        EnumC5425kq2 c;
        boolean z2;
        Iterator it2;
        Iterator it3;
        List list;
        List list2;
        EnumC6640pi enumC6640pi2;
        C50 c50;
        int i2;
        W82 w82;
        boolean booleanValue2;
        boolean z3;
        EnumC6640pi enumC6640pi3;
        boolean z4;
        int i3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.Y;
        EnumC6640pi enumC6640pi4 = EnumC6640pi.O;
        C50 c502 = this.b0;
        int i5 = 1;
        if (i4 == 0) {
            LX2.c(obj);
            try {
                Object obj2 = C6425oq2.a;
                c = C6425oq2.c(c502.a);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (c != EnumC5425kq2.Q && c != EnumC5425kq2.S && c != EnumC5425kq2.R) {
                z2 = false;
                rk1 = Boolean.valueOf(z2);
                Boolean bool = Boolean.FALSE;
                z = rk1 instanceof RK1;
                Object obj3 = rk1;
                if (z) {
                    obj3 = bool;
                }
                booleanValue = ((Boolean) obj3).booleanValue();
                if (booleanValue) {
                    try {
                        rk12 = Boolean.valueOf(C7752u92.a.g(c502.a));
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    Boolean bool2 = Boolean.FALSE;
                    boolean z5 = rk12 instanceof RK1;
                    Object obj4 = rk12;
                    if (z5) {
                        obj4 = bool2;
                    }
                    if (((Boolean) obj4).booleanValue()) {
                        i = 1;
                        it = this.a0.iterator();
                        enumC6640pi = null;
                        if (it.hasNext()) {
                        }
                    }
                }
                i = 0;
                it = this.a0.iterator();
                enumC6640pi = null;
                if (it.hasNext()) {
                }
            }
            z2 = true;
            rk1 = Boolean.valueOf(z2);
            Boolean bool3 = Boolean.FALSE;
            z = rk1 instanceof RK1;
            Object obj32 = rk1;
            if (z) {
            }
            booleanValue = ((Boolean) obj32).booleanValue();
            if (booleanValue) {
            }
            i = 0;
            it = this.a0.iterator();
            enumC6640pi = null;
            if (it.hasNext()) {
            }
        } else if (i4 == 1) {
            i = this.X;
            boolean z6 = this.W;
            EnumC6640pi enumC6640pi5 = this.V;
            Iterator it4 = this.U;
            List list3 = this.T;
            w82 = this.S;
            Iterator it5 = this.R;
            EnumC6640pi enumC6640pi6 = (EnumC6640pi) this.Z;
            LX2.c(obj);
            enumC6640pi2 = enumC6640pi4;
            c50 = c502;
            list2 = list3;
            i2 = 1;
            booleanValue2 = ((Boolean) obj).booleanValue();
            z3 = z6;
            it2 = it5;
            it3 = it4;
            enumC6640pi = enumC6640pi5;
            enumC6640pi3 = enumC6640pi6;
            if (booleanValue2 != 0) {
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.X;
            boolean z7 = this.W;
            EnumC6640pi enumC6640pi7 = this.V;
            Iterator it6 = this.U;
            List list4 = this.T;
            w82 = this.S;
            Iterator it7 = this.R;
            enumC6640pi3 = (EnumC6640pi) this.Z;
            LX2.c(obj);
            z3 = z7;
            enumC6640pi2 = enumC6640pi4;
            c50 = c502;
            Object b = obj;
            list2 = list4;
            it2 = it7;
            i2 = 1;
            it3 = it6;
            booleanValue2 = ((Boolean) b).booleanValue();
            enumC6640pi = enumC6640pi7;
            if (booleanValue2 != 0) {
                i5 = i2;
                c502 = c50;
                it = it2;
                booleanValue = z3;
                enumC6640pi4 = enumC6640pi2;
                if (it.hasNext()) {
                    W82 w822 = (W82) it.next();
                    int i6 = i != 0 ? i5 : 0;
                    EnumC6640pi enumC6640pi8 = EnumC6640pi.P;
                    if (enumC6640pi == enumC6640pi8) {
                        list = Collections.singletonList(enumC6640pi8);
                    } else if (booleanValue && i6 != 0) {
                        list = TK.m(enumC6640pi4, enumC6640pi8);
                    } else if (enumC6640pi == enumC6640pi4) {
                        list = TK.m(enumC6640pi4, enumC6640pi8);
                    } else {
                        EnumC6640pi enumC6640pi9 = EnumC6640pi.N;
                        list = booleanValue ? TK.m(enumC6640pi9, enumC6640pi4, enumC6640pi8) : TK.m(enumC6640pi9, enumC6640pi8);
                    }
                    it3 = list.iterator();
                    boolean z8 = booleanValue;
                    it2 = it;
                    EnumC6640pi enumC6640pi10 = enumC6640pi;
                    W82 w823 = w822;
                    if (!it3.hasNext()) {
                        enumC6640pi7 = (EnumC6640pi) it3.next();
                        int ordinal = enumC6640pi7.ordinal();
                        C50 c503 = c502;
                        long j = this.c0;
                        if (ordinal == 0) {
                            int i7 = i;
                            EnumC6640pi enumC6640pi11 = enumC6640pi10;
                            list2 = list;
                            enumC6640pi2 = enumC6640pi4;
                            c50 = c503;
                            W82 w824 = w823;
                            boolean z9 = z8;
                            C7752u92 c7752u92 = C7752u92.a;
                            Context context = c50.a;
                            this.Z = enumC6640pi11;
                            this.R = it2;
                            this.S = w824;
                            this.T = list2;
                            this.U = it3;
                            this.V = enumC6640pi7;
                            this.W = z9;
                            this.X = i7;
                            i2 = 1;
                            this.Y = 1;
                            Object j2 = C7752u92.j(context, w824, j, this);
                            if (j2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            w82 = w824;
                            i = i7;
                            Iterator it8 = it3;
                            Iterator it9 = it2;
                            booleanValue2 = ((Boolean) j2).booleanValue();
                            z3 = z9;
                            it2 = it9;
                            it3 = it8;
                            enumC6640pi = enumC6640pi7;
                            enumC6640pi3 = enumC6640pi11;
                            if (booleanValue2 != 0) {
                                w823 = w82;
                                c502 = c50;
                                list = list2;
                                enumC6640pi4 = enumC6640pi2;
                                i5 = i2;
                                enumC6640pi10 = enumC6640pi3;
                                z8 = z3;
                                if (!it3.hasNext()) {
                                    booleanValue = z8;
                                    it = it2;
                                    enumC6640pi = enumC6640pi10;
                                    i = i;
                                    if (it.hasNext()) {
                                        return C0589Fq2.a;
                                    }
                                }
                            }
                        } else if (ordinal == i5) {
                            c50 = c503;
                            int i8 = i != 0 ? i5 : 0;
                            if (SK.K(list) == enumC6640pi4) {
                                i3 = i5;
                                z4 = z8;
                            } else {
                                z4 = z8;
                                i3 = 0;
                            }
                            long max = i3 != 0 ? Math.max(j, 8000L) : 8000L;
                            this.Z = enumC6640pi10;
                            this.R = it2;
                            this.S = w823;
                            this.T = list;
                            this.U = it3;
                            this.V = enumC6640pi7;
                            boolean z10 = z4;
                            this.W = z10;
                            this.X = i;
                            this.Y = 2;
                            W82 w825 = w823;
                            enumC6640pi2 = enumC6640pi4;
                            W82 w826 = w823;
                            boolean z11 = i8;
                            int i9 = i;
                            EnumC6640pi enumC6640pi12 = enumC6640pi10;
                            z3 = z10;
                            List list5 = list;
                            long j3 = max;
                            Iterator it10 = it3;
                            b = C50.b(this.b0, w825, z11, j3, this);
                            if (b == enumC7579tT) {
                                return enumC7579tT;
                            }
                            w82 = w826;
                            it6 = it10;
                            list4 = list5;
                            enumC6640pi7 = enumC6640pi7;
                            it7 = it2;
                            enumC6640pi3 = enumC6640pi12;
                            i = i9;
                            list2 = list4;
                            it2 = it7;
                            i2 = 1;
                            it3 = it6;
                            booleanValue2 = ((Boolean) b).booleanValue();
                            enumC6640pi = enumC6640pi7;
                            if (booleanValue2 != 0) {
                            }
                        } else {
                            if (ordinal != 2) {
                                throw new RuntimeException();
                            }
                            File file = W5.a;
                            W5.c("EVENT device voice: ".concat(AbstractC1564Pa2.p0(40, w823.a)));
                            c50 = c503;
                            c50.b.post(new RunnableC4731i40(5, c50, w823));
                            enumC6640pi2 = enumC6640pi4;
                            int i10 = i5;
                            z3 = z8;
                            enumC6640pi3 = enumC6640pi10;
                            i2 = i10 == true ? 1 : 0;
                            list2 = list;
                            w82 = w823;
                            booleanValue2 = i10;
                            enumC6640pi = enumC6640pi7;
                            if (booleanValue2 != 0) {
                            }
                        }
                    }
                }
            }
        }
    }
}
