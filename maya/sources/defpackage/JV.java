package defpackage;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class JV extends AbstractC4476h30 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public JV(C3419cq1 c3419cq1, CP cp) {
        this.b = c3419cq1;
        this.c = cp;
    }

    @Override // defpackage.AbstractC4476h30
    public void a() {
        switch (this.a) {
            case 0:
                ((CP) this.c).O = AbstractC7542tJ2.a;
                return;
            default:
                return;
        }
    }

    @Override // defpackage.AbstractC4476h30
    public final void b() {
        InputFilter[] filters;
        int length;
        switch (this.a) {
            case 0:
                ((InterfaceC1367Nd1) this.b).setValue(Boolean.TRUE);
                ((CP) this.c).O = new C5697lw0(true);
                return;
            default:
                TextView textView = (TextView) ((WeakReference) this.b).get();
                InputFilter inputFilter = (InputFilter) ((WeakReference) this.c).get();
                if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                    return;
                }
                for (InputFilter inputFilter2 : filters) {
                    if (inputFilter2 == inputFilter) {
                        if (textView.isAttachedToWindow()) {
                            CharSequence text = textView.getText();
                            C4976j30 a = C4976j30.a();
                            if (text == null) {
                                length = 0;
                            } else {
                                a.getClass();
                                length = text.length();
                            }
                            CharSequence g = a.g(0, length, 0, text);
                            if (text == g) {
                                return;
                            }
                            int selectionStart = Selection.getSelectionStart(g);
                            int selectionEnd = Selection.getSelectionEnd(g);
                            textView.setText(g);
                            if (g instanceof Spannable) {
                                Spannable spannable = (Spannable) g;
                                if (selectionStart >= 0 && selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionStart, selectionEnd);
                                    return;
                                } else if (selectionStart >= 0) {
                                    Selection.setSelection(spannable, selectionStart);
                                    return;
                                } else {
                                    if (selectionEnd >= 0) {
                                        Selection.setSelection(spannable, selectionEnd);
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    public JV(TextView textView, C6727q30 c6727q30) {
        this.b = new WeakReference(textView);
        this.c = new WeakReference(c6727q30);
    }
}
