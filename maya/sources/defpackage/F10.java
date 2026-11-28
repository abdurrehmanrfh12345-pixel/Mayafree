package defpackage;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Set;
import org.tensorflow.lite.Interpreter;

/* loaded from: classes.dex */
public final class F10 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ F10(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int intValue = ((Number) obj).intValue();
                Interpreter interpreter = (Interpreter) this.b;
                Integer valueOf = Integer.valueOf(G10.b(intValue, interpreter.getInputTensor(intValue).name()));
                int intValue2 = ((Number) obj2).intValue();
                return AbstractC6467p03.b(valueOf, Integer.valueOf(G10.b(intValue2, interpreter.getInputTensor(intValue2).name())));
            case 1:
                int intValue3 = ((Number) obj2).intValue();
                double[] dArr = (double[]) this.b;
                return AbstractC6467p03.b(Double.valueOf(dArr[intValue3]), Double.valueOf(dArr[((Number) obj).intValue()]));
            case 2:
                HashMap hashMap = (HashMap) this.b;
                return AbstractC6467p03.b((Comparable) hashMap.get((String) obj2), (Comparable) hashMap.get((String) obj));
            case 3:
                QP0 qp0 = (QP0) this.b;
                return AbstractC6467p03.b(Integer.valueOf(QP0.a(qp0, (C5377ke2) obj)), Integer.valueOf(QP0.a(qp0, (C5377ke2) obj2)));
            case 4:
                ((MayaAccessibilityService) this.b).getClass();
                Rect d = MayaAccessibilityService.d((AccessibilityNodeInfo) obj);
                int i = Reader.READ_DONE;
                Integer valueOf2 = Integer.valueOf(d != null ? d.top : Integer.MAX_VALUE);
                Rect d2 = MayaAccessibilityService.d((AccessibilityNodeInfo) obj2);
                if (d2 != null) {
                    i = d2.top;
                }
                return AbstractC6467p03.b(valueOf2, Integer.valueOf(i));
            case 5:
                String str = ((C9127zf) obj2).a;
                Set set = (Set) this.b;
                return AbstractC6467p03.b(Boolean.valueOf(set.contains(str)), Boolean.valueOf(set.contains(((C9127zf) obj).a)));
            case 6:
                int intValue4 = ((Number) obj).intValue();
                ArrayList arrayList = (ArrayList) this.b;
                return AbstractC6467p03.b((Long) arrayList.get(intValue4), (Long) arrayList.get(((Number) obj2).intValue()));
            case 7:
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.b;
                Double d3 = (Double) interfaceC0543Ff0.l((String) obj2);
                Double valueOf3 = Double.valueOf(d3 != null ? d3.doubleValue() : 0.0d);
                Double d4 = (Double) interfaceC0543Ff0.l((String) obj);
                return AbstractC6467p03.b(valueOf3, Double.valueOf(d4 != null ? d4.doubleValue() : 0.0d));
            case 8:
                long longValue = ((Number) obj).longValue();
                C7621td1 c7621td1 = (C7621td1) this.b;
                return AbstractC6467p03.b(Integer.valueOf(c7621td1.b(longValue)), Integer.valueOf(c7621td1.b(((Number) obj2).longValue())));
            case 9:
                ((C9114zb2) this.b).getClass();
                return AbstractC6467p03.b(Long.valueOf(C9114zb2.g(C9114zb2.n((C4363gb2) obj))), Long.valueOf(C9114zb2.g(C9114zb2.n((C4363gb2) obj2))));
            default:
                C1937Sq c1937Sq = (C1937Sq) this.b;
                return AbstractC6467p03.b(Integer.valueOf(AbstractC5543lJ2.b(c1937Sq, (C2177Uy) obj2)), Integer.valueOf(AbstractC5543lJ2.b(c1937Sq, (C2177Uy) obj)));
        }
    }
}
