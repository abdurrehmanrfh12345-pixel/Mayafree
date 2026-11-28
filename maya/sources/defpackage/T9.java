package defpackage;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.focus.b;

/* loaded from: classes.dex */
public final /* synthetic */ class T9 extends AbstractC1790Rf0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T9(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.V = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        ContentCaptureSession a;
        EnumC1778Rc0 enumC1778Rc0;
        C0589Fq2 c0589Fq2;
        C1056Kd1 c1056Kd1;
        C1056Kd1 c1056Kd12;
        C0531Fc0 c0531Fc0;
        C1056Kd1 c1056Kd13;
        int i;
        Object[] objArr;
        long[] jArr;
        EnumC1778Rc0 enumC1778Rc02;
        int i2;
        C1056Kd1 c1056Kd14;
        Object[] objArr2;
        long[] jArr2;
        C0531Fc0 c0531Fc02;
        C1056Kd1 c1056Kd15;
        EnumC1778Rc0 enumC1778Rc03;
        C2199Vd1 c2199Vd1;
        C2199Vd1 c2199Vd12;
        C1056Kd1 c1056Kd16;
        C1056Kd1 c1056Kd17;
        C0531Fc0 c0531Fc03;
        C1056Kd1 c1056Kd18;
        int i3;
        C2199Vd1 c2199Vd13;
        Object[] objArr3;
        long[] jArr3;
        int i4;
        EnumC1778Rc0 enumC1778Rc04;
        C0589Fq2 c0589Fq22;
        Object[] objArr4;
        long[] jArr4;
        C2199Vd1 c2199Vd14;
        C2199Vd1 c2199Vd15;
        long[] jArr5;
        EnumC1778Rc0 enumC1778Rc05;
        C0589Fq2 c0589Fq23;
        EnumC1778Rc0 enumC1778Rc06;
        int i5;
        C2199Vd1 c2199Vd16;
        EnumC1778Rc0 enumC1778Rc07 = EnumC1778Rc0.P;
        C0589Fq2 c0589Fq24 = C0589Fq2.a;
        Object obj = this.O;
        switch (this.V) {
            case 0:
                C5822mR c5822mR = null;
                View view = (View) obj;
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 30) {
                    AbstractC4694hv2.a(view, 1);
                }
                if (i6 >= 29 && (a = AbstractC4443gv2.a(view)) != null) {
                    c5822mR = new C5822mR(a, view);
                }
                return c5822mR;
            case 1:
                C4105fa c4105fa = (C4105fa) obj;
                if (c4105fa.isFocused() || c4105fa.hasFocus()) {
                    c4105fa.clearFocus();
                }
                return c0589Fq24;
            case 2:
                return ((C4105fa) obj).t();
            case 3:
                C0531Fc0 c0531Fc04 = (C0531Fc0) obj;
                C1056Kd1 c1056Kd19 = c0531Fc04.e;
                Object[] objArr5 = c1056Kd19.b;
                long[] jArr6 = c1056Kd19.a;
                int length = jArr6.length - 2;
                char c = 7;
                C1056Kd1 c1056Kd110 = c0531Fc04.c;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j = jArr6[i7];
                        c1056Kd1 = c1056Kd19;
                        if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8 - ((~(i7 - length)) >>> 31);
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j & 255) < 128) {
                                    AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) ((InterfaceC1258Mc0) objArr5[(i7 << 3) + i9]);
                                    AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.N;
                                    objArr4 = objArr5;
                                    if (abstractC0112Bb12.Z) {
                                        C2199Vd1 c2199Vd17 = null;
                                        while (abstractC0112Bb12 != null) {
                                            C2199Vd1 c2199Vd18 = c2199Vd17;
                                            if (abstractC0112Bb12 instanceof C1882Sc0) {
                                                c1056Kd110.a((C1882Sc0) abstractC0112Bb12);
                                            } else if ((abstractC0112Bb12.P & 1024) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                                                AbstractC0112Bb1 abstractC0112Bb13 = ((AbstractC9091zW) abstractC0112Bb12).b0;
                                                jArr5 = jArr6;
                                                int i10 = 0;
                                                while (abstractC0112Bb13 != null) {
                                                    C0589Fq2 c0589Fq25 = c0589Fq24;
                                                    if ((abstractC0112Bb13.P & 1024) != 0) {
                                                        i10++;
                                                        if (i10 == 1) {
                                                            enumC1778Rc06 = enumC1778Rc07;
                                                            abstractC0112Bb12 = abstractC0112Bb13;
                                                        } else {
                                                            if (c2199Vd18 == null) {
                                                                enumC1778Rc06 = enumC1778Rc07;
                                                                i5 = i10;
                                                                c2199Vd16 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                            } else {
                                                                enumC1778Rc06 = enumC1778Rc07;
                                                                i5 = i10;
                                                                c2199Vd16 = c2199Vd18;
                                                            }
                                                            if (abstractC0112Bb12 != null) {
                                                                c2199Vd16.c(abstractC0112Bb12);
                                                                abstractC0112Bb12 = null;
                                                            }
                                                            c2199Vd16.c(abstractC0112Bb13);
                                                            c2199Vd18 = c2199Vd16;
                                                            i10 = i5;
                                                        }
                                                    } else {
                                                        enumC1778Rc06 = enumC1778Rc07;
                                                    }
                                                    abstractC0112Bb13 = abstractC0112Bb13.S;
                                                    c0589Fq24 = c0589Fq25;
                                                    enumC1778Rc07 = enumC1778Rc06;
                                                }
                                                enumC1778Rc05 = enumC1778Rc07;
                                                c0589Fq23 = c0589Fq24;
                                                if (i10 == 1) {
                                                    c2199Vd17 = c2199Vd18;
                                                    jArr6 = jArr5;
                                                    c0589Fq24 = c0589Fq23;
                                                    enumC1778Rc07 = enumC1778Rc05;
                                                }
                                                c2199Vd17 = c2199Vd18;
                                                abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd17);
                                                jArr6 = jArr5;
                                                c0589Fq24 = c0589Fq23;
                                                enumC1778Rc07 = enumC1778Rc05;
                                            }
                                            enumC1778Rc05 = enumC1778Rc07;
                                            c0589Fq23 = c0589Fq24;
                                            jArr5 = jArr6;
                                            c2199Vd17 = c2199Vd18;
                                            abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd17);
                                            jArr6 = jArr5;
                                            c0589Fq24 = c0589Fq23;
                                            enumC1778Rc07 = enumC1778Rc05;
                                        }
                                        enumC1778Rc04 = enumC1778Rc07;
                                        c0589Fq22 = c0589Fq24;
                                        jArr4 = jArr6;
                                        AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb1.N;
                                        if (!abstractC0112Bb14.Z) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        C2199Vd1 c2199Vd19 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        AbstractC0112Bb1 abstractC0112Bb15 = abstractC0112Bb14.S;
                                        if (abstractC0112Bb15 == null) {
                                            AbstractC4793iJ2.a(c2199Vd19, abstractC0112Bb14);
                                        } else {
                                            c2199Vd19.c(abstractC0112Bb15);
                                        }
                                        while (c2199Vd19.m()) {
                                            AbstractC0112Bb1 abstractC0112Bb16 = (AbstractC0112Bb1) c2199Vd19.o(c2199Vd19.P - 1);
                                            if ((abstractC0112Bb16.Q & 1024) == 0) {
                                                AbstractC4793iJ2.a(c2199Vd19, abstractC0112Bb16);
                                            } else {
                                                while (true) {
                                                    if (abstractC0112Bb16 == null) {
                                                        break;
                                                    }
                                                    if ((abstractC0112Bb16.P & 1024) != 0) {
                                                        C2199Vd1 c2199Vd110 = null;
                                                        while (abstractC0112Bb16 != null) {
                                                            if (abstractC0112Bb16 instanceof C1882Sc0) {
                                                                c1056Kd110.a((C1882Sc0) abstractC0112Bb16);
                                                            } else if ((abstractC0112Bb16.P & 1024) != 0 && (abstractC0112Bb16 instanceof AbstractC9091zW)) {
                                                                AbstractC0112Bb1 abstractC0112Bb17 = ((AbstractC9091zW) abstractC0112Bb16).b0;
                                                                int i11 = 0;
                                                                while (abstractC0112Bb17 != null) {
                                                                    if ((abstractC0112Bb17.P & 1024) != 0) {
                                                                        i11++;
                                                                        if (i11 == 1) {
                                                                            c2199Vd15 = c2199Vd19;
                                                                            abstractC0112Bb16 = abstractC0112Bb17;
                                                                        } else {
                                                                            if (c2199Vd110 == null) {
                                                                                c2199Vd15 = c2199Vd19;
                                                                                c2199Vd110 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                                            } else {
                                                                                c2199Vd15 = c2199Vd19;
                                                                            }
                                                                            if (abstractC0112Bb16 != null) {
                                                                                c2199Vd110.c(abstractC0112Bb16);
                                                                                abstractC0112Bb16 = null;
                                                                            }
                                                                            c2199Vd110.c(abstractC0112Bb17);
                                                                        }
                                                                    } else {
                                                                        c2199Vd15 = c2199Vd19;
                                                                    }
                                                                    abstractC0112Bb17 = abstractC0112Bb17.S;
                                                                    c2199Vd19 = c2199Vd15;
                                                                }
                                                                c2199Vd14 = c2199Vd19;
                                                                if (i11 == 1) {
                                                                    c2199Vd19 = c2199Vd14;
                                                                }
                                                                abstractC0112Bb16 = AbstractC4793iJ2.b(c2199Vd110);
                                                                c2199Vd19 = c2199Vd14;
                                                            }
                                                            c2199Vd14 = c2199Vd19;
                                                            abstractC0112Bb16 = AbstractC4793iJ2.b(c2199Vd110);
                                                            c2199Vd19 = c2199Vd14;
                                                        }
                                                    } else {
                                                        abstractC0112Bb16 = abstractC0112Bb16.S;
                                                        c2199Vd19 = c2199Vd19;
                                                    }
                                                }
                                            }
                                        }
                                        j >>= 8;
                                        i9++;
                                        objArr5 = objArr4;
                                        jArr6 = jArr4;
                                        c0589Fq24 = c0589Fq22;
                                        enumC1778Rc07 = enumC1778Rc04;
                                    } else {
                                        enumC1778Rc04 = enumC1778Rc07;
                                        c0589Fq22 = c0589Fq24;
                                    }
                                } else {
                                    enumC1778Rc04 = enumC1778Rc07;
                                    c0589Fq22 = c0589Fq24;
                                    objArr4 = objArr5;
                                }
                                jArr4 = jArr6;
                                j >>= 8;
                                i9++;
                                objArr5 = objArr4;
                                jArr6 = jArr4;
                                c0589Fq24 = c0589Fq22;
                                enumC1778Rc07 = enumC1778Rc04;
                            }
                            enumC1778Rc0 = enumC1778Rc07;
                            c0589Fq2 = c0589Fq24;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i4 = 1;
                            if (i8 != 8) {
                            }
                        } else {
                            enumC1778Rc0 = enumC1778Rc07;
                            c0589Fq2 = c0589Fq24;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i4 = 1;
                        }
                        if (i7 != length) {
                            i7 += i4;
                            c1056Kd19 = c1056Kd1;
                            objArr5 = objArr3;
                            jArr6 = jArr3;
                            c0589Fq24 = c0589Fq2;
                            enumC1778Rc07 = enumC1778Rc0;
                            c = 7;
                        }
                    }
                } else {
                    enumC1778Rc0 = enumC1778Rc07;
                    c0589Fq2 = c0589Fq24;
                    c1056Kd1 = c1056Kd19;
                }
                c1056Kd1.b();
                C1056Kd1 c1056Kd111 = c0531Fc04.d;
                Object[] objArr6 = c1056Kd111.b;
                long[] jArr7 = c1056Kd111.a;
                int length2 = jArr7.length - 2;
                C1056Kd1 c1056Kd112 = c0531Fc04.f;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j2 = jArr7[i12];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j2 & 255) < 128) {
                                    InterfaceC9116zc0 interfaceC9116zc0 = (InterfaceC9116zc0) objArr6[(i12 << 3) + i14];
                                    AbstractC0112Bb1 abstractC0112Bb18 = (AbstractC0112Bb1) interfaceC9116zc0;
                                    objArr2 = objArr6;
                                    AbstractC0112Bb1 abstractC0112Bb19 = abstractC0112Bb18.N;
                                    jArr2 = jArr7;
                                    if (abstractC0112Bb19.Z) {
                                        EnumC1778Rc0 enumC1778Rc08 = enumC1778Rc0;
                                        boolean z = false;
                                        boolean z2 = true;
                                        C1882Sc0 c1882Sc0 = null;
                                        C2199Vd1 c2199Vd111 = null;
                                        while (abstractC0112Bb19 != null) {
                                            EnumC1778Rc0 enumC1778Rc09 = enumC1778Rc08;
                                            if (abstractC0112Bb19 instanceof C1882Sc0) {
                                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb19;
                                                if (c1882Sc0 != null) {
                                                    z = true;
                                                }
                                                if (c1056Kd110.c(c1882Sc02)) {
                                                    c1056Kd112.a(c1882Sc02);
                                                    z2 = false;
                                                }
                                                c1056Kd16 = c1056Kd111;
                                                c1882Sc0 = c1882Sc02;
                                            } else if ((abstractC0112Bb19.P & 1024) == 0 || !(abstractC0112Bb19 instanceof AbstractC9091zW)) {
                                                c1056Kd16 = c1056Kd111;
                                            } else {
                                                AbstractC0112Bb1 abstractC0112Bb110 = ((AbstractC9091zW) abstractC0112Bb19).b0;
                                                c1056Kd17 = c1056Kd1;
                                                int i15 = 0;
                                                while (abstractC0112Bb110 != null) {
                                                    C0531Fc0 c0531Fc05 = c0531Fc04;
                                                    if ((abstractC0112Bb110.P & 1024) != 0) {
                                                        i15++;
                                                        if (i15 == 1) {
                                                            c1056Kd18 = c1056Kd111;
                                                            abstractC0112Bb19 = abstractC0112Bb110;
                                                        } else {
                                                            if (c2199Vd111 == null) {
                                                                c1056Kd18 = c1056Kd111;
                                                                i3 = i15;
                                                                c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                            } else {
                                                                c1056Kd18 = c1056Kd111;
                                                                i3 = i15;
                                                                c2199Vd13 = c2199Vd111;
                                                            }
                                                            if (abstractC0112Bb19 != null) {
                                                                c2199Vd13.c(abstractC0112Bb19);
                                                                abstractC0112Bb19 = null;
                                                            }
                                                            c2199Vd13.c(abstractC0112Bb110);
                                                            c2199Vd111 = c2199Vd13;
                                                            i15 = i3;
                                                        }
                                                    } else {
                                                        c1056Kd18 = c1056Kd111;
                                                    }
                                                    abstractC0112Bb110 = abstractC0112Bb110.S;
                                                    c0531Fc04 = c0531Fc05;
                                                    c1056Kd111 = c1056Kd18;
                                                }
                                                c1056Kd16 = c1056Kd111;
                                                c0531Fc03 = c0531Fc04;
                                                if (i15 == 1) {
                                                    enumC1778Rc08 = enumC1778Rc09;
                                                    c1056Kd1 = c1056Kd17;
                                                    c0531Fc04 = c0531Fc03;
                                                    c1056Kd111 = c1056Kd16;
                                                }
                                                abstractC0112Bb19 = AbstractC4793iJ2.b(c2199Vd111);
                                                enumC1778Rc08 = enumC1778Rc09;
                                                c1056Kd1 = c1056Kd17;
                                                c0531Fc04 = c0531Fc03;
                                                c1056Kd111 = c1056Kd16;
                                            }
                                            c0531Fc03 = c0531Fc04;
                                            c1056Kd17 = c1056Kd1;
                                            abstractC0112Bb19 = AbstractC4793iJ2.b(c2199Vd111);
                                            enumC1778Rc08 = enumC1778Rc09;
                                            c1056Kd1 = c1056Kd17;
                                            c0531Fc04 = c0531Fc03;
                                            c1056Kd111 = c1056Kd16;
                                        }
                                        c1056Kd14 = c1056Kd111;
                                        enumC1778Rc03 = enumC1778Rc08;
                                        c0531Fc02 = c0531Fc04;
                                        c1056Kd15 = c1056Kd1;
                                        AbstractC0112Bb1 abstractC0112Bb111 = abstractC0112Bb18.N;
                                        if (!abstractC0112Bb111.Z) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        C2199Vd1 c2199Vd112 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        AbstractC0112Bb1 abstractC0112Bb112 = abstractC0112Bb111.S;
                                        if (abstractC0112Bb112 == null) {
                                            AbstractC4793iJ2.a(c2199Vd112, abstractC0112Bb111);
                                        } else {
                                            c2199Vd112.c(abstractC0112Bb112);
                                        }
                                        while (c2199Vd112.m()) {
                                            AbstractC0112Bb1 abstractC0112Bb113 = (AbstractC0112Bb1) c2199Vd112.o(c2199Vd112.P - 1);
                                            if ((abstractC0112Bb113.Q & 1024) == 0) {
                                                AbstractC4793iJ2.a(c2199Vd112, abstractC0112Bb113);
                                            } else {
                                                while (abstractC0112Bb113 != null) {
                                                    if ((abstractC0112Bb113.P & 1024) != 0) {
                                                        C2199Vd1 c2199Vd113 = null;
                                                        while (abstractC0112Bb113 != null) {
                                                            if (abstractC0112Bb113 instanceof C1882Sc0) {
                                                                C1882Sc0 c1882Sc03 = (C1882Sc0) abstractC0112Bb113;
                                                                if (c1882Sc0 != null) {
                                                                    z = true;
                                                                }
                                                                if (c1056Kd110.c(c1882Sc03)) {
                                                                    c1056Kd112.a(c1882Sc03);
                                                                    z2 = false;
                                                                }
                                                                c1882Sc0 = c1882Sc03;
                                                            } else if ((abstractC0112Bb113.P & 1024) != 0 && (abstractC0112Bb113 instanceof AbstractC9091zW)) {
                                                                AbstractC0112Bb1 abstractC0112Bb114 = ((AbstractC9091zW) abstractC0112Bb113).b0;
                                                                int i16 = 0;
                                                                while (abstractC0112Bb114 != null) {
                                                                    if ((abstractC0112Bb114.P & 1024) != 0) {
                                                                        i16++;
                                                                        if (i16 == 1) {
                                                                            c2199Vd12 = c2199Vd112;
                                                                            abstractC0112Bb113 = abstractC0112Bb114;
                                                                        } else {
                                                                            if (c2199Vd113 == null) {
                                                                                c2199Vd12 = c2199Vd112;
                                                                                c2199Vd113 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                                            } else {
                                                                                c2199Vd12 = c2199Vd112;
                                                                            }
                                                                            if (abstractC0112Bb113 != null) {
                                                                                c2199Vd113.c(abstractC0112Bb113);
                                                                                abstractC0112Bb113 = null;
                                                                            }
                                                                            c2199Vd113.c(abstractC0112Bb114);
                                                                            abstractC0112Bb114 = abstractC0112Bb114.S;
                                                                            c2199Vd112 = c2199Vd12;
                                                                        }
                                                                    } else {
                                                                        c2199Vd12 = c2199Vd112;
                                                                    }
                                                                    abstractC0112Bb114 = abstractC0112Bb114.S;
                                                                    c2199Vd112 = c2199Vd12;
                                                                }
                                                                c2199Vd1 = c2199Vd112;
                                                                if (i16 == 1) {
                                                                    c2199Vd112 = c2199Vd1;
                                                                }
                                                                abstractC0112Bb113 = AbstractC4793iJ2.b(c2199Vd113);
                                                                c2199Vd112 = c2199Vd1;
                                                            }
                                                            c2199Vd1 = c2199Vd112;
                                                            abstractC0112Bb113 = AbstractC4793iJ2.b(c2199Vd113);
                                                            c2199Vd112 = c2199Vd1;
                                                        }
                                                    } else {
                                                        abstractC0112Bb113 = abstractC0112Bb113.S;
                                                        c2199Vd112 = c2199Vd112;
                                                    }
                                                }
                                            }
                                            c2199Vd112 = c2199Vd112;
                                        }
                                        if (z2) {
                                            interfaceC9116zc0.X(z ? BQ2.e(interfaceC9116zc0) : c1882Sc0 != null ? c1882Sc0.R0() : enumC1778Rc03);
                                        }
                                        j2 >>= 8;
                                        i14++;
                                        objArr6 = objArr2;
                                        jArr7 = jArr2;
                                        enumC1778Rc0 = enumC1778Rc03;
                                        c1056Kd1 = c1056Kd15;
                                        c0531Fc04 = c0531Fc02;
                                        c1056Kd111 = c1056Kd14;
                                    } else {
                                        EnumC1778Rc0 enumC1778Rc010 = enumC1778Rc0;
                                        interfaceC9116zc0.X(enumC1778Rc010);
                                        c1056Kd14 = c1056Kd111;
                                        enumC1778Rc03 = enumC1778Rc010;
                                        c0531Fc02 = c0531Fc04;
                                        c1056Kd15 = c1056Kd1;
                                    }
                                } else {
                                    c1056Kd14 = c1056Kd111;
                                    objArr2 = objArr6;
                                    jArr2 = jArr7;
                                    c0531Fc02 = c0531Fc04;
                                    c1056Kd15 = c1056Kd1;
                                    enumC1778Rc03 = enumC1778Rc0;
                                }
                                j2 >>= 8;
                                i14++;
                                objArr6 = objArr2;
                                jArr7 = jArr2;
                                enumC1778Rc0 = enumC1778Rc03;
                                c1056Kd1 = c1056Kd15;
                                c0531Fc04 = c0531Fc02;
                                c1056Kd111 = c1056Kd14;
                            }
                            c1056Kd12 = c1056Kd111;
                            objArr = objArr6;
                            jArr = jArr7;
                            c0531Fc0 = c0531Fc04;
                            c1056Kd13 = c1056Kd1;
                            enumC1778Rc02 = enumC1778Rc0;
                            i2 = 1;
                            if (i13 != 8) {
                            }
                        } else {
                            c1056Kd12 = c1056Kd111;
                            objArr = objArr6;
                            jArr = jArr7;
                            c0531Fc0 = c0531Fc04;
                            c1056Kd13 = c1056Kd1;
                            enumC1778Rc02 = enumC1778Rc0;
                            i2 = 1;
                        }
                        if (i12 != length2) {
                            i12 += i2;
                            objArr6 = objArr;
                            jArr7 = jArr;
                            enumC1778Rc0 = enumC1778Rc02;
                            c1056Kd1 = c1056Kd13;
                            c0531Fc04 = c0531Fc0;
                            c1056Kd111 = c1056Kd12;
                        }
                    }
                } else {
                    c1056Kd12 = c1056Kd111;
                    c0531Fc0 = c0531Fc04;
                    c1056Kd13 = c1056Kd1;
                }
                c1056Kd12.b();
                Object[] objArr7 = c1056Kd110.b;
                long[] jArr8 = c1056Kd110.a;
                int length3 = jArr8.length - 2;
                if (length3 >= 0) {
                    int i17 = 0;
                    while (true) {
                        long j3 = jArr8[i17];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i18 = 8 - ((~(i17 - length3)) >>> 31);
                            for (int i19 = 0; i19 < i18; i19++) {
                                if ((j3 & 255) < 128) {
                                    C1882Sc0 c1882Sc04 = (C1882Sc0) objArr7[(i17 << 3) + i19];
                                    if (c1882Sc04.Z) {
                                        EnumC1778Rc0 R0 = c1882Sc04.R0();
                                        c1882Sc04.U0();
                                        if (R0 != c1882Sc04.R0() || c1056Kd112.c(c1882Sc04)) {
                                            BQ2.h(c1882Sc04);
                                        }
                                    }
                                }
                                j3 >>= 8;
                            }
                            i = 1;
                            if (i18 != 8) {
                            }
                        } else {
                            i = 1;
                        }
                        if (i17 != length3) {
                            i17 += i;
                        }
                    }
                }
                c1056Kd110.b();
                c1056Kd112.b();
                c0531Fc0.b.a();
                if (!c1056Kd13.g()) {
                    EX2.e("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!c1056Kd12.g()) {
                    EX2.e("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (c1056Kd110.g()) {
                    return c0589Fq2;
                }
                EX2.e("Unprocessed FocusTarget nodes");
                throw null;
            case 4:
                b bVar = (b) obj;
                if (bVar.f.R0() == enumC1778Rc07) {
                    bVar.c.a();
                }
                return c0589Fq24;
            case 5:
                return U41.m((U41) obj);
            case 6:
                return U41.m((U41) obj);
            case 7:
                ((C3642dj1) obj).f();
                return c0589Fq24;
            case 8:
                ((C3642dj1) obj).f();
                return c0589Fq24;
            case 9:
                C8827yS1 c8827yS1 = (C8827yS1) obj;
                c8827yS1.b();
                c8827yS1.i();
                return c0589Fq24;
            default:
                ((C8827yS1) obj).k();
                return c0589Fq24;
        }
    }
}
