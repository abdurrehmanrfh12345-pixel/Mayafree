package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* renamed from: Vb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2191Vb1 {
    public long a;
    public final SparseLongArray b = new SparseLongArray();
    public final SparseBooleanArray c = new SparseBooleanArray();
    public final ArrayList d = new ArrayList();
    public int e = -1;
    public int f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4275gF2 a(MotionEvent motionEvent, InterfaceC4258gB1 interfaceC4258gB1) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        long j;
        long j2;
        long o;
        long a;
        long C;
        int toolType;
        int i3;
        int historySize;
        int i4;
        char c;
        char c2;
        long j3;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.b;
        SparseBooleanArray sparseBooleanArray = this.c;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.e || source != this.f) {
                this.e = toolType2;
                this.f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j4 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j5 = this.a;
                this.a = j5 + 1;
                sparseLongArray.put(pointerId, j5);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j6 = this.a;
                this.a = j6 + 1;
                sparseLongArray.put(pointerId2, j6);
            }
        }
        boolean z3 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z4 = actionMasked == 8;
        if (z3) {
            i = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i = 1;
        }
        int actionIndex2 = actionMasked != i ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i5 = 0;
        while (i5 < pointerCount) {
            boolean z5 = (z3 || i5 == actionIndex2 || (z4 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i5);
            int indexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (indexOfKey >= 0) {
                z = z3;
                z2 = z4;
                j = sparseLongArray.valueAt(indexOfKey);
            } else {
                z = z3;
                long j7 = this.a;
                z2 = z4;
                this.a = j7 + j4;
                sparseLongArray.put(pointerId3, j7);
                j = j7;
            }
            float pressure = motionEvent.getPressure(i5);
            long a2 = HO2.a(motionEvent.getX(i5), motionEvent.getY(i5));
            long a3 = C7891ui1.a(a2, 0.0f, 3);
            if (i5 == 0) {
                a = HO2.a(motionEvent.getRawX(), motionEvent.getRawY());
                C = ((C4105fa) interfaceC4258gB1).C(a);
            } else if (Build.VERSION.SDK_INT >= 29) {
                a = C2295Wb1.a.a(motionEvent, i5);
                C = ((C4105fa) interfaceC4258gB1).C(a);
            } else {
                j2 = a2;
                o = ((C4105fa) interfaceC4258gB1).o(a2);
                toolType = motionEvent.getToolType(i5);
                if (toolType != 0) {
                    if (toolType == 1) {
                        i3 = 1;
                    } else if (toolType == 2) {
                        i3 = 3;
                    } else if (toolType == 3) {
                        i3 = 2;
                    } else if (toolType == 4) {
                        i3 = 4;
                    }
                    ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    for (i4 = 0; i4 < historySize; i4++) {
                        float historicalX = motionEvent.getHistoricalX(i5, i4);
                        float historicalY = motionEvent.getHistoricalY(i5, i4);
                        if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                            long a4 = HO2.a(historicalX, historicalY);
                            arrayList2.add(new C7410sn0(motionEvent.getHistoricalEventTime(i4), a4, a4));
                        }
                    }
                    if (motionEvent.getActionMasked() == 8) {
                        c = '\n';
                        c2 = '\t';
                        j3 = HO2.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                    } else {
                        c = '\n';
                        c2 = '\t';
                        j3 = 0;
                    }
                    arrayList.add(new QA1(j, motionEvent.getEventTime(), o, j2, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList2, j3, a3));
                    i5++;
                    z3 = z;
                    z4 = z2;
                    j4 = 1;
                }
                i3 = 0;
                ArrayList arrayList22 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i4 < historySize) {
                }
                if (motionEvent.getActionMasked() == 8) {
                }
                arrayList.add(new QA1(j, motionEvent.getEventTime(), o, j2, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList22, j3, a3));
                i5++;
                z3 = z;
                z4 = z2;
                j4 = 1;
            }
            o = a;
            j2 = C;
            toolType = motionEvent.getToolType(i5);
            if (toolType != 0) {
            }
            i3 = 0;
            ArrayList arrayList222 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i4 < historySize) {
            }
            if (motionEvent.getActionMasked() == 8) {
            }
            arrayList.add(new QA1(j, motionEvent.getEventTime(), o, j2, z5, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList222, j3, a3));
            i5++;
            z3 = z;
            z4 = z2;
            j4 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i2 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i2 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int keyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i6 = i2;
                while (true) {
                    if (i6 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(keyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i6) == keyAt) {
                        break;
                    }
                    i6++;
                }
            }
        }
        motionEvent.getEventTime();
        return new C4275gF2(13, arrayList, motionEvent);
    }
}
