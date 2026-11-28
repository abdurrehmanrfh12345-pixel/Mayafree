package defpackage;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.regex.Pattern;

/* renamed from: Am0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0051Am0 {
    public static final C0051Am0 a = new Object();

    private final void C(C7032rH0 c7032rH0, SelectGesture selectGesture, C8900yk2 c8900yk2) {
        RectF selectionArea;
        int granularity;
        if (c8900yk2 != null) {
            selectionArea = selectGesture.getSelectionArea();
            WF1 i = VU2.i(selectionArea);
            granularity = selectGesture.getGranularity();
            long f = LT2.f(c7032rH0, i, G(granularity));
            C7032rH0 c7032rH02 = c8900yk2.d;
            if (c7032rH02 != null) {
                c7032rH02.g(f);
            }
            C7032rH0 c7032rH03 = c8900yk2.d;
            if (c7032rH03 != null) {
                c7032rH03.f(C4904il2.b);
            }
            if (C4904il2.b(f)) {
                return;
            }
            c8900yk2.u(false);
            c8900yk2.r(EnumC2438Xl0.N);
        }
    }

    private final void D(AbstractC0581Fo2 abstractC0581Fo2, SelectGesture selectGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        VU2.i(selectionArea);
        granularity = selectGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final void E(C7032rH0 c7032rH0, SelectRangeGesture selectRangeGesture, C8900yk2 c8900yk2) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        if (c8900yk2 != null) {
            selectionStartArea = selectRangeGesture.getSelectionStartArea();
            WF1 i = VU2.i(selectionStartArea);
            selectionEndArea = selectRangeGesture.getSelectionEndArea();
            WF1 i2 = VU2.i(selectionEndArea);
            granularity = selectRangeGesture.getGranularity();
            long c = LT2.c(c7032rH0, i, i2, G(granularity));
            C7032rH0 c7032rH02 = c8900yk2.d;
            if (c7032rH02 != null) {
                c7032rH02.g(c);
            }
            C7032rH0 c7032rH03 = c8900yk2.d;
            if (c7032rH03 != null) {
                c7032rH03.f(C4904il2.b);
            }
            if (C4904il2.b(c)) {
                return;
            }
            c8900yk2.u(false);
            c8900yk2.r(EnumC2438Xl0.N);
        }
    }

    private final void F(AbstractC0581Fo2 abstractC0581Fo2, SelectRangeGesture selectRangeGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        VU2.i(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        VU2.i(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final int G(int i) {
        return i != 1 ? 0 : 1;
    }

    private final int a(AbstractC0581Fo2 abstractC0581Fo2, HandwritingGesture handwritingGesture) {
        throw null;
    }

    private final int b(HandwritingGesture handwritingGesture, InterfaceC0543Ff0 interfaceC0543Ff0) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        interfaceC0543Ff0.l(new EL(fallbackText, 1));
        return 5;
    }

    private final int c(C7032rH0 c7032rH0, DeleteGesture deleteGesture, C9119zd c9119zd, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int granularity;
        RectF deletionArea;
        granularity = deleteGesture.getGranularity();
        int G = G(granularity);
        deletionArea = deleteGesture.getDeletionArea();
        long f = LT2.f(c7032rH0, VU2.i(deletionArea), G);
        if (C4904il2.b(f)) {
            return a.b(AbstractC8906ym0.j(deleteGesture), interfaceC0543Ff0);
        }
        h(f, c9119zd, G == 1, interfaceC0543Ff0);
        return 1;
    }

    private final int d(AbstractC0581Fo2 abstractC0581Fo2, DeleteGesture deleteGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        int granularity;
        RectF deletionArea;
        granularity = deleteGesture.getGranularity();
        G(granularity);
        deletionArea = deleteGesture.getDeletionArea();
        VU2.i(deletionArea);
        throw null;
    }

    private final int e(C7032rH0 c7032rH0, DeleteRangeGesture deleteRangeGesture, C9119zd c9119zd, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        granularity = deleteRangeGesture.getGranularity();
        int G = G(granularity);
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        WF1 i = VU2.i(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        long c = LT2.c(c7032rH0, i, VU2.i(deletionEndArea), G);
        if (C4904il2.b(c)) {
            return a.b(AbstractC8906ym0.j(deleteRangeGesture), interfaceC0543Ff0);
        }
        h(c, c9119zd, G == 1, interfaceC0543Ff0);
        return 1;
    }

    private final int f(AbstractC0581Fo2 abstractC0581Fo2, DeleteRangeGesture deleteRangeGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        granularity = deleteRangeGesture.getGranularity();
        G(granularity);
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        VU2.i(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        VU2.i(deletionEndArea);
        throw null;
    }

    private final void g(AbstractC0581Fo2 abstractC0581Fo2, long j, boolean z) {
        if (!z) {
            throw null;
        }
        throw null;
    }

    private final void h(long j, C9119zd c9119zd, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (z) {
            int i = C4904il2.c;
            int i2 = (int) (j >> 32);
            int i3 = (int) (j & 4294967295L);
            int codePointBefore = i2 > 0 ? Character.codePointBefore(c9119zd, i2) : 10;
            int codePointAt = i3 < c9119zd.length() ? Character.codePointAt(c9119zd, i3) : 10;
            if (LT2.i(codePointBefore) && (LT2.h(codePointAt) || LT2.g(codePointAt))) {
                do {
                    i2 -= Character.charCount(codePointBefore);
                    if (i2 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(c9119zd, i2);
                    }
                } while (LT2.i(codePointBefore));
                j = JO2.a(i2, i3);
            } else if (LT2.i(codePointAt) && (LT2.h(codePointBefore) || LT2.g(codePointBefore))) {
                do {
                    i3 += Character.charCount(codePointAt);
                    if (i3 == c9119zd.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(c9119zd, i3);
                    }
                } while (LT2.i(codePointAt));
                j = JO2.a(i2, i3);
            }
        }
        int i4 = (int) (4294967295L & j);
        interfaceC0543Ff0.l(new C0155Bm0(new InterfaceC8222w20[]{new C7585tU1(i4, i4), new GW(C4904il2.c(j), 0)}));
    }

    private final int k(C7032rH0 c7032rH0, InsertGesture insertGesture, InterfaceC5194jv2 interfaceC5194jv2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        PointF insertionPoint;
        C2436Xk2 d;
        String textToInsert;
        C2332Wk2 c2332Wk2;
        C2332Wk2 c2332Wk22;
        C2091Uc1 c2091Uc1;
        GD0 c;
        long v;
        int e;
        if (interfaceC5194jv2 == null) {
            return b(AbstractC8906ym0.j(insertGesture), interfaceC0543Ff0);
        }
        insertionPoint = insertGesture.getInsertionPoint();
        long a2 = HO2.a(insertionPoint.x, insertionPoint.y);
        C2436Xk2 d2 = c7032rH0.d();
        int e2 = (d2 == null || (c2332Wk22 = d2.a) == null || (c2091Uc1 = c2332Wk22.b) == null || (c = c7032rH0.c()) == null || (e = LT2.e(c2091Uc1, (v = c.v(a2)), interfaceC5194jv2)) == -1) ? -1 : c2091Uc1.e(C7891ui1.a(v, (c2091Uc1.b(e) + c2091Uc1.d(e)) / 2.0f, 1));
        if (e2 == -1 || !((d = c7032rH0.d()) == null || (c2332Wk2 = d.a) == null || !LT2.d(c2332Wk2, e2))) {
            return b(AbstractC8906ym0.j(insertGesture), interfaceC0543Ff0);
        }
        textToInsert = insertGesture.getTextToInsert();
        m(e2, textToInsert, interfaceC0543Ff0);
        return 1;
    }

    private final int l(AbstractC0581Fo2 abstractC0581Fo2, InsertGesture insertGesture, AbstractC2540Yk2 abstractC2540Yk2, InterfaceC5194jv2 interfaceC5194jv2) {
        PointF insertionPoint;
        insertionPoint = insertGesture.getInsertionPoint();
        HO2.a(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    private final void m(int i, String str, InterfaceC0543Ff0 interfaceC0543Ff0) {
        interfaceC0543Ff0.l(new C0155Bm0(new InterfaceC8222w20[]{new C7585tU1(i, i), new EL(str, 1)}));
    }

    private final int n(C7032rH0 c7032rH0, JoinOrSplitGesture joinOrSplitGesture, C9119zd c9119zd, InterfaceC5194jv2 interfaceC5194jv2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        PointF joinOrSplitPoint;
        C2436Xk2 d;
        C2332Wk2 c2332Wk2;
        C2332Wk2 c2332Wk22;
        C2091Uc1 c2091Uc1;
        GD0 c;
        long v;
        int e;
        if (interfaceC5194jv2 == null) {
            return b(AbstractC8906ym0.j(joinOrSplitGesture), interfaceC0543Ff0);
        }
        joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long a2 = HO2.a(joinOrSplitPoint.x, joinOrSplitPoint.y);
        C2436Xk2 d2 = c7032rH0.d();
        int e2 = (d2 == null || (c2332Wk22 = d2.a) == null || (c2091Uc1 = c2332Wk22.b) == null || (c = c7032rH0.c()) == null || (e = LT2.e(c2091Uc1, (v = c.v(a2)), interfaceC5194jv2)) == -1) ? -1 : c2091Uc1.e(C7891ui1.a(v, (c2091Uc1.b(e) + c2091Uc1.d(e)) / 2.0f, 1));
        if (e2 == -1 || !((d = c7032rH0.d()) == null || (c2332Wk2 = d.a) == null || !LT2.d(c2332Wk2, e2))) {
            return b(AbstractC8906ym0.j(joinOrSplitGesture), interfaceC0543Ff0);
        }
        int i = e2;
        while (i > 0) {
            int codePointBefore = Character.codePointBefore(c9119zd, i);
            if (!LT2.h(codePointBefore)) {
                break;
            }
            i -= Character.charCount(codePointBefore);
        }
        while (e2 < c9119zd.length()) {
            int codePointAt = Character.codePointAt(c9119zd, e2);
            if (!LT2.h(codePointAt)) {
                break;
            }
            e2 += Character.charCount(codePointAt);
        }
        long a3 = JO2.a(i, e2);
        if (C4904il2.b(a3)) {
            m((int) (a3 >> 32), " ", interfaceC0543Ff0);
        } else {
            h(a3, c9119zd, false, interfaceC0543Ff0);
        }
        return 1;
    }

    private final int o(AbstractC0581Fo2 abstractC0581Fo2, JoinOrSplitGesture joinOrSplitGesture, AbstractC2540Yk2 abstractC2540Yk2, InterfaceC5194jv2 interfaceC5194jv2) {
        throw null;
    }

    private final int p(C7032rH0 c7032rH0, RemoveSpaceGesture removeSpaceGesture, C9119zd c9119zd, InterfaceC5194jv2 interfaceC5194jv2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        PointF startPoint;
        PointF endPoint;
        long j;
        int i;
        int i2;
        int i3;
        String sb;
        C2436Xk2 d = c7032rH0.d();
        C2332Wk2 c2332Wk2 = d != null ? d.a : null;
        startPoint = removeSpaceGesture.getStartPoint();
        long a2 = HO2.a(startPoint.x, startPoint.y);
        endPoint = removeSpaceGesture.getEndPoint();
        long a3 = HO2.a(endPoint.x, endPoint.y);
        GD0 c = c7032rH0.c();
        if (c2332Wk2 == null || c == null) {
            j = C4904il2.b;
        } else {
            long v = c.v(a2);
            long v2 = c.v(a3);
            C2091Uc1 c2091Uc1 = c2332Wk2.b;
            int e = LT2.e(c2091Uc1, v, interfaceC5194jv2);
            int e2 = LT2.e(c2091Uc1, v2, interfaceC5194jv2);
            if (e != -1) {
                if (e2 != -1) {
                    e = Math.min(e, e2);
                }
                e2 = e;
            } else if (e2 == -1) {
                j = C4904il2.b;
            }
            float b = (c2091Uc1.b(e2) + c2091Uc1.d(e2)) / 2;
            j = c2091Uc1.f(new WF1(Math.min(C7891ui1.e(v), C7891ui1.e(v2)), b - 0.1f, Math.max(C7891ui1.e(v), C7891ui1.e(v2)), b + 0.1f), 0, C1779Rc1.a0);
        }
        if (C4904il2.b(j)) {
            return a.b(AbstractC8906ym0.j(removeSpaceGesture), interfaceC0543Ff0);
        }
        String obj = c9119zd.subSequence(C4904il2.e(j), C4904il2.d(j)).toString();
        C3577dT0 a4 = YV2.a(Pattern.compile("\\s+").matcher(obj), 0, obj);
        if (a4 == null) {
            sb = obj.toString();
            i2 = -1;
            i = -1;
        } else {
            int length = obj.length();
            StringBuilder sb2 = new StringBuilder(length);
            int i4 = 0;
            i = -1;
            while (true) {
                sb2.append((CharSequence) obj, i4, a4.b().N);
                if (i == -1) {
                    i = a4.b().N;
                }
                i2 = a4.b().O + 1;
                sb2.append((CharSequence) "");
                i3 = a4.b().O + 1;
                a4 = a4.c();
                if (i3 >= length || a4 == null) {
                    break;
                }
                i4 = i3;
            }
            if (i3 < length) {
                sb2.append((CharSequence) obj, i3, length);
            }
            sb = sb2.toString();
        }
        if (i == -1 || i2 == -1) {
            return b(AbstractC8906ym0.j(removeSpaceGesture), interfaceC0543Ff0);
        }
        int i5 = (int) (j >> 32);
        interfaceC0543Ff0.l(new C0155Bm0(new InterfaceC8222w20[]{new C7585tU1(i5 + i, i5 + i2), new EL(sb.substring(i, sb.length() - (C4904il2.c(j) - i2)), 1)}));
        return 1;
    }

    private final int q(AbstractC0581Fo2 abstractC0581Fo2, RemoveSpaceGesture removeSpaceGesture, AbstractC2540Yk2 abstractC2540Yk2, InterfaceC5194jv2 interfaceC5194jv2) {
        throw null;
    }

    private final int r(C7032rH0 c7032rH0, SelectGesture selectGesture, C8900yk2 c8900yk2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        WF1 i = VU2.i(selectionArea);
        granularity = selectGesture.getGranularity();
        long f = LT2.f(c7032rH0, i, G(granularity));
        if (C4904il2.b(f)) {
            return a.b(AbstractC8906ym0.j(selectGesture), interfaceC0543Ff0);
        }
        v(f, c8900yk2, interfaceC0543Ff0);
        return 1;
    }

    private final int s(AbstractC0581Fo2 abstractC0581Fo2, SelectGesture selectGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        VU2.i(selectionArea);
        granularity = selectGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final int t(C7032rH0 c7032rH0, SelectRangeGesture selectRangeGesture, C8900yk2 c8900yk2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        WF1 i = VU2.i(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        WF1 i2 = VU2.i(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        long c = LT2.c(c7032rH0, i, i2, G(granularity));
        if (C4904il2.b(c)) {
            return a.b(AbstractC8906ym0.j(selectRangeGesture), interfaceC0543Ff0);
        }
        v(c, c8900yk2, interfaceC0543Ff0);
        return 1;
    }

    private final int u(AbstractC0581Fo2 abstractC0581Fo2, SelectRangeGesture selectRangeGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        VU2.i(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        VU2.i(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final void v(long j, C8900yk2 c8900yk2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i = C4904il2.c;
        interfaceC0543Ff0.l(new C7585tU1((int) (j >> 32), (int) (j & 4294967295L)));
        if (c8900yk2 != null) {
            c8900yk2.h(true);
        }
    }

    private final void w(C7032rH0 c7032rH0, DeleteGesture deleteGesture, C8900yk2 c8900yk2) {
        RectF deletionArea;
        int granularity;
        if (c8900yk2 != null) {
            deletionArea = deleteGesture.getDeletionArea();
            WF1 i = VU2.i(deletionArea);
            granularity = deleteGesture.getGranularity();
            long f = LT2.f(c7032rH0, i, G(granularity));
            C7032rH0 c7032rH02 = c8900yk2.d;
            if (c7032rH02 != null) {
                c7032rH02.f(f);
            }
            C7032rH0 c7032rH03 = c8900yk2.d;
            if (c7032rH03 != null) {
                c7032rH03.g(C4904il2.b);
            }
            if (C4904il2.b(f)) {
                return;
            }
            c8900yk2.u(false);
            c8900yk2.r(EnumC2438Xl0.N);
        }
    }

    private final void x(AbstractC0581Fo2 abstractC0581Fo2, DeleteGesture deleteGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        RectF deletionArea;
        int granularity;
        deletionArea = deleteGesture.getDeletionArea();
        VU2.i(deletionArea);
        granularity = deleteGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final void y(C7032rH0 c7032rH0, DeleteRangeGesture deleteRangeGesture, C8900yk2 c8900yk2) {
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        if (c8900yk2 != null) {
            deletionStartArea = deleteRangeGesture.getDeletionStartArea();
            WF1 i = VU2.i(deletionStartArea);
            deletionEndArea = deleteRangeGesture.getDeletionEndArea();
            WF1 i2 = VU2.i(deletionEndArea);
            granularity = deleteRangeGesture.getGranularity();
            long c = LT2.c(c7032rH0, i, i2, G(granularity));
            C7032rH0 c7032rH02 = c8900yk2.d;
            if (c7032rH02 != null) {
                c7032rH02.f(c);
            }
            C7032rH0 c7032rH03 = c8900yk2.d;
            if (c7032rH03 != null) {
                c7032rH03.g(C4904il2.b);
            }
            if (C4904il2.b(c)) {
                return;
            }
            c8900yk2.u(false);
            c8900yk2.r(EnumC2438Xl0.N);
        }
    }

    private final void z(AbstractC0581Fo2 abstractC0581Fo2, DeleteRangeGesture deleteRangeGesture, AbstractC2540Yk2 abstractC2540Yk2) {
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        VU2.i(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        VU2.i(deletionEndArea);
        granularity = deleteRangeGesture.getGranularity();
        G(granularity);
        throw null;
    }

    public final boolean A(C7032rH0 c7032rH0, PreviewableHandwritingGesture previewableHandwritingGesture, C8900yk2 c8900yk2, CancellationSignal cancellationSignal) {
        C2332Wk2 c2332Wk2;
        C2228Vk2 c2228Vk2;
        C9119zd c9119zd = c7032rH0.j;
        if (c9119zd == null) {
            return false;
        }
        C2436Xk2 d = c7032rH0.d();
        if (!c9119zd.equals((d == null || (c2332Wk2 = d.a) == null || (c2228Vk2 = c2332Wk2.a) == null) ? null : c2228Vk2.a)) {
            return false;
        }
        if (AbstractC8906ym0.r(previewableHandwritingGesture)) {
            C(c7032rH0, AbstractC8906ym0.l(previewableHandwritingGesture), c8900yk2);
        } else if (AbstractC5111jb.q(previewableHandwritingGesture)) {
            w(c7032rH0, AbstractC5111jb.g(previewableHandwritingGesture), c8900yk2);
        } else if (AbstractC5111jb.v(previewableHandwritingGesture)) {
            E(c7032rH0, AbstractC5111jb.k(previewableHandwritingGesture), c8900yk2);
        } else {
            if (!AbstractC5111jb.x(previewableHandwritingGesture)) {
                return false;
            }
            y(c7032rH0, AbstractC5111jb.h(previewableHandwritingGesture), c8900yk2);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new IO(c8900yk2, 1));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, android.os.CancellationSignal$OnCancelListener] */
    public final boolean B(AbstractC0581Fo2 abstractC0581Fo2, PreviewableHandwritingGesture previewableHandwritingGesture, AbstractC2540Yk2 abstractC2540Yk2, CancellationSignal cancellationSignal) {
        if (AbstractC8906ym0.r(previewableHandwritingGesture)) {
            D(abstractC0581Fo2, AbstractC8906ym0.l(previewableHandwritingGesture), abstractC2540Yk2);
        } else if (AbstractC5111jb.q(previewableHandwritingGesture)) {
            x(abstractC0581Fo2, AbstractC5111jb.g(previewableHandwritingGesture), abstractC2540Yk2);
        } else if (AbstractC5111jb.v(previewableHandwritingGesture)) {
            F(abstractC0581Fo2, AbstractC5111jb.k(previewableHandwritingGesture), abstractC2540Yk2);
        } else {
            if (!AbstractC5111jb.x(previewableHandwritingGesture)) {
                return false;
            }
            z(abstractC0581Fo2, AbstractC5111jb.h(previewableHandwritingGesture), abstractC2540Yk2);
        }
        if (cancellationSignal == 0) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new Object());
        return true;
    }

    public final int i(C7032rH0 c7032rH0, HandwritingGesture handwritingGesture, C8900yk2 c8900yk2, InterfaceC5194jv2 interfaceC5194jv2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C2332Wk2 c2332Wk2;
        C2228Vk2 c2228Vk2;
        C9119zd c9119zd = c7032rH0.j;
        if (c9119zd == null) {
            return 3;
        }
        C2436Xk2 d = c7032rH0.d();
        if (!c9119zd.equals((d == null || (c2332Wk2 = d.a) == null || (c2228Vk2 = c2332Wk2.a) == null) ? null : c2228Vk2.a)) {
            return 3;
        }
        if (AbstractC8906ym0.r(handwritingGesture)) {
            return r(c7032rH0, AbstractC8906ym0.l(handwritingGesture), c8900yk2, interfaceC0543Ff0);
        }
        if (AbstractC5111jb.q(handwritingGesture)) {
            return c(c7032rH0, AbstractC5111jb.g(handwritingGesture), c9119zd, interfaceC0543Ff0);
        }
        if (AbstractC5111jb.v(handwritingGesture)) {
            return t(c7032rH0, AbstractC5111jb.k(handwritingGesture), c8900yk2, interfaceC0543Ff0);
        }
        if (AbstractC5111jb.x(handwritingGesture)) {
            return e(c7032rH0, AbstractC5111jb.h(handwritingGesture), c9119zd, interfaceC0543Ff0);
        }
        if (AbstractC8906ym0.o(handwritingGesture)) {
            return n(c7032rH0, AbstractC8906ym0.k(handwritingGesture), c9119zd, interfaceC5194jv2, interfaceC0543Ff0);
        }
        if (AbstractC5111jb.z(handwritingGesture)) {
            return k(c7032rH0, AbstractC5111jb.i(handwritingGesture), interfaceC5194jv2, interfaceC0543Ff0);
        }
        if (AbstractC5111jb.B(handwritingGesture)) {
            return p(c7032rH0, AbstractC5111jb.j(handwritingGesture), c9119zd, interfaceC5194jv2, interfaceC0543Ff0);
        }
        return 2;
    }

    public final int j(AbstractC0581Fo2 abstractC0581Fo2, HandwritingGesture handwritingGesture, AbstractC2540Yk2 abstractC2540Yk2, InterfaceC5194jv2 interfaceC5194jv2) {
        if (AbstractC8906ym0.r(handwritingGesture)) {
            return s(abstractC0581Fo2, AbstractC8906ym0.l(handwritingGesture), abstractC2540Yk2);
        }
        if (AbstractC5111jb.q(handwritingGesture)) {
            return d(abstractC0581Fo2, AbstractC5111jb.g(handwritingGesture), abstractC2540Yk2);
        }
        if (AbstractC5111jb.v(handwritingGesture)) {
            return u(abstractC0581Fo2, AbstractC5111jb.k(handwritingGesture), abstractC2540Yk2);
        }
        if (AbstractC5111jb.x(handwritingGesture)) {
            return f(abstractC0581Fo2, AbstractC5111jb.h(handwritingGesture), abstractC2540Yk2);
        }
        if (AbstractC8906ym0.o(handwritingGesture)) {
            return o(abstractC0581Fo2, AbstractC8906ym0.k(handwritingGesture), abstractC2540Yk2, interfaceC5194jv2);
        }
        if (AbstractC5111jb.z(handwritingGesture)) {
            return l(abstractC0581Fo2, AbstractC5111jb.i(handwritingGesture), abstractC2540Yk2, interfaceC5194jv2);
        }
        if (AbstractC5111jb.B(handwritingGesture)) {
            return q(abstractC0581Fo2, AbstractC5111jb.j(handwritingGesture), abstractC2540Yk2, interfaceC5194jv2);
        }
        return 2;
    }
}
