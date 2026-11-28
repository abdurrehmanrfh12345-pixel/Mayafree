package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import defpackage.AbstractC2617Ze;
import defpackage.AbstractC2652Zm2;
import defpackage.AbstractC3941ev2;
import defpackage.AbstractC4834iU;
import defpackage.AbstractC8211w;
import defpackage.AbstractC8521xE1;
import defpackage.C0556Fi1;
import defpackage.C2818aR1;
import defpackage.C3820eR1;
import defpackage.C4071fR1;
import defpackage.C5073jR1;
import defpackage.C5324kR1;
import defpackage.C6291oJ0;
import defpackage.InterfaceC4322gR1;
import defpackage.InterfaceC4573hR1;
import defpackage.InterfaceC4824iR1;
import defpackage.QI0;
import defpackage.QK;
import defpackage.RunnableC3069bR1;
import defpackage.VG;
import defpackage.ViewOnClickListenerC2088Ub2;
import defpackage.ViewOnFocusChangeListenerC3319cR1;
import defpackage.ViewOnLayoutChangeListenerC3570dR1;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends QI0 implements QK {
    public static final VG T0;
    public View.OnFocusChangeListener A0;
    public View.OnClickListener B0;
    public boolean C0;
    public boolean D0;
    public AbstractC4834iU E0;
    public boolean F0;
    public CharSequence G0;
    public boolean H0;
    public boolean I0;
    public int J0;
    public boolean K0;
    public CharSequence L0;
    public boolean M0;
    public int N0;
    public SearchableInfo O0;
    public Bundle P0;
    public final RunnableC3069bR1 Q0;
    public final RunnableC3069bR1 R0;
    public final WeakHashMap S0;
    public final SearchAutoComplete f0;
    public final View g0;
    public final View h0;
    public final View i0;
    public final ImageView j0;
    public final ImageView k0;
    public final ImageView l0;
    public final ImageView m0;
    public final View n0;
    public C5324kR1 o0;
    public final Rect p0;
    public final Rect q0;
    public final int[] r0;
    public final int[] s0;
    public final ImageView t0;
    public final Drawable u0;
    public final int v0;
    public final int w0;
    public final Intent x0;
    public final Intent y0;
    public final CharSequence z0;

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends AbstractC2617Ze {
        public int R;
        public SearchView S;
        public boolean T;
        public final d U;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.U = new d(this);
            this.R = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            VG vg = SearchView.T0;
            vg.getClass();
            VG.a();
            Method method = vg.c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.R <= 0 || super.enoughToFilter();
        }

        @Override // defpackage.AbstractC2617Ze, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.T) {
                d dVar = this.U;
                removeCallbacks(dVar);
                post(dVar);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.S;
            searchView.u(searchView.D0);
            searchView.post(searchView.Q0);
            if (searchView.f0.hasFocus()) {
                searchView.j();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.S.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.S.hasFocus() && getVisibility() == 0) {
                this.T = true;
                Context context = getContext();
                VG vg = SearchView.T0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.U;
            if (!z) {
                this.T = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.T = true;
                    return;
                }
                this.T = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.S = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.R = i;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [VG, java.lang.Object] */
    static {
        VG vg = null;
        if (Build.VERSION.SDK_INT < 29) {
            ?? obj = new Object();
            obj.a = null;
            obj.b = null;
            obj.c = null;
            VG.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                obj.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                obj.b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                obj.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            vg = obj;
        }
        T0 = vg;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f0;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.I0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f0;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.I0 = false;
    }

    public int getImeOptions() {
        return this.f0.getImeOptions();
    }

    public int getInputType() {
        return this.f0.getInputType();
    }

    public int getMaxWidth() {
        return this.J0;
    }

    public CharSequence getQuery() {
        return this.f0.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.G0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.O0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.z0 : getContext().getText(this.O0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.w0;
    }

    public int getSuggestionRowLayout() {
        return this.v0;
    }

    public AbstractC4834iU getSuggestionsAdapter() {
        return this.E0;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.L0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.P0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.O0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.P0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        int i = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f0;
        if (i >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        VG vg = T0;
        vg.getClass();
        VG.a();
        Method method = vg.a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        vg.getClass();
        VG.a();
        Method method2 = vg.b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void k() {
        SearchAutoComplete searchAutoComplete = this.f0;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.C0) {
            clearFocus();
            u(true);
        }
    }

    public final void l(int i) {
        String h;
        Cursor cursor = this.E0.P;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                try {
                    int i2 = ViewOnClickListenerC2088Ub2.k0;
                    String h2 = ViewOnClickListenerC2088Ub2.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (h2 == null) {
                        h2 = this.O0.getSuggestIntentAction();
                    }
                    if (h2 == null) {
                        h2 = "android.intent.action.SEARCH";
                    }
                    String h3 = ViewOnClickListenerC2088Ub2.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (h3 == null) {
                        h3 = this.O0.getSuggestIntentData();
                    }
                    if (h3 != null && (h = ViewOnClickListenerC2088Ub2.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        h3 = h3 + "/" + Uri.encode(h);
                    }
                    intent = h(h2, h3 == null ? null : Uri.parse(h3), ViewOnClickListenerC2088Ub2.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC2088Ub2.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
                } catch (RuntimeException unused) {
                }
            } catch (RuntimeException unused2) {
                cursor.getPosition();
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException unused3) {
                    intent.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f0;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void m(int i) {
        Editable text = this.f0.getText();
        Cursor cursor = this.E0.P;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        String c = this.E0.c(cursor);
        if (c != null) {
            setQuery(c);
        } else {
            setQuery(text);
        }
    }

    public final void n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f0;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.O0 != null) {
            getContext().startActivity(h("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.Q0);
        post(this.R0);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.QI0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int[] iArr = this.r0;
            SearchAutoComplete searchAutoComplete = this.f0;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.s0;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i6;
            int height = searchAutoComplete.getHeight() + i5;
            Rect rect = this.p0;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.q0;
            rect2.set(i7, 0, i8, i9);
            C5324kR1 c5324kR1 = this.o0;
            if (c5324kR1 == null) {
                C5324kR1 c5324kR12 = new C5324kR1(rect2, rect, searchAutoComplete);
                this.o0 = c5324kR12;
                setTouchDelegate(c5324kR12);
            } else {
                c5324kR1.b.set(rect2);
                Rect rect3 = c5324kR1.d;
                rect3.set(rect2);
                int i10 = -c5324kR1.e;
                rect3.inset(i10, i10);
                c5324kR1.c.set(rect);
            }
        }
    }

    @Override // defpackage.QI0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.D0) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.J0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.J0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.J0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5073jR1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5073jR1 c5073jR1 = (C5073jR1) parcelable;
        super.onRestoreInstanceState(c5073jR1.N);
        u(c5073jR1.P);
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, w, jR1] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? abstractC8211w = new AbstractC8211w(super.onSaveInstanceState());
        abstractC8211w.P = this.D0;
        return abstractC8211w;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.Q0);
    }

    public final void p() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f0.getText());
        if (!z2 && (!this.C0 || this.M0)) {
            z = false;
        }
        int i = z ? 0 : 8;
        ImageView imageView = this.l0;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void q() {
        int[] iArr = this.f0.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.h0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.i0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void r() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z = this.C0;
        SearchAutoComplete searchAutoComplete = this.f0;
        if (z && (drawable = this.u0) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.I0 || !isFocusable()) {
            return false;
        }
        if (this.D0) {
            return super.requestFocus(i, rect);
        }
        boolean requestFocus = this.f0.requestFocus(i, rect);
        if (requestFocus) {
            u(false);
        }
        return requestFocus;
    }

    public final void s() {
        this.i0.setVisibility(((this.F0 || this.K0) && !this.D0 && (this.k0.getVisibility() == 0 || this.m0.getVisibility() == 0)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.P0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            k();
            return;
        }
        u(false);
        SearchAutoComplete searchAutoComplete = this.f0;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.B0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.C0 == z) {
            return;
        }
        this.C0 = z;
        u(z);
        r();
    }

    public void setImeOptions(int i) {
        this.f0.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.f0.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.J0 = i;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC4322gR1 interfaceC4322gR1) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.A0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC4573hR1 interfaceC4573hR1) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.B0 = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC4824iR1 interfaceC4824iR1) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.G0 = charSequence;
        r();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.H0 = z;
        AbstractC4834iU abstractC4834iU = this.E0;
        if (abstractC4834iU instanceof ViewOnClickListenerC2088Ub2) {
            ((ViewOnClickListenerC2088Ub2) abstractC4834iU).c0 = z ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.O0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f0;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.O0.getImeOptions());
            int inputType = this.O0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.O0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            AbstractC4834iU abstractC4834iU = this.E0;
            if (abstractC4834iU != null) {
                abstractC4834iU.b(null);
            }
            if (this.O0.getSuggestAuthority() != null) {
                ViewOnClickListenerC2088Ub2 viewOnClickListenerC2088Ub2 = new ViewOnClickListenerC2088Ub2(getContext(), this, this.O0, this.S0);
                this.E0 = viewOnClickListenerC2088Ub2;
                searchAutoComplete.setAdapter(viewOnClickListenerC2088Ub2);
                ((ViewOnClickListenerC2088Ub2) this.E0).c0 = this.H0 ? 2 : 1;
            }
            r();
        }
        SearchableInfo searchableInfo2 = this.O0;
        boolean z = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.O0.getVoiceSearchLaunchWebSearch()) {
                intent = this.x0;
            } else if (this.O0.getVoiceSearchLaunchRecognizer()) {
                intent = this.y0;
            }
            if (intent != null) {
                z = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.K0 = z;
        if (z) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        u(this.D0);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.F0 = z;
        u(this.D0);
    }

    public void setSuggestionsAdapter(AbstractC4834iU abstractC4834iU) {
        this.E0 = abstractC4834iU;
        this.f0.setAdapter(abstractC4834iU);
    }

    public final void t(boolean z) {
        boolean z2 = this.F0;
        this.k0.setVisibility((!z2 || !(z2 || this.K0) || this.D0 || !hasFocus() || (!z && this.K0)) ? 8 : 0);
    }

    public final void u(boolean z) {
        this.D0 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.f0.getText());
        this.j0.setVisibility(i2);
        t(!isEmpty);
        this.g0.setVisibility(z ? 8 : 0);
        ImageView imageView = this.t0;
        imageView.setVisibility((imageView.getDrawable() == null || this.C0) ? 8 : 0);
        p();
        if (this.K0 && !this.D0 && isEmpty) {
            this.k0.setVisibility(8);
            i = 0;
        }
        this.m0.setVisibility(i);
        s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p0 = new Rect();
        this.q0 = new Rect();
        this.r0 = new int[2];
        this.s0 = new int[2];
        this.Q0 = new RunnableC3069bR1(this, 0);
        this.R0 = new RunnableC3069bR1(this, 1);
        this.S0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        C3820eR1 c3820eR1 = new C3820eR1(this);
        C4071fR1 c4071fR1 = new C4071fR1(this);
        C6291oJ0 c6291oJ0 = new C6291oJ0(this, 1);
        C2818aR1 c2818aR1 = new C2818aR1(this);
        int[] iArr = AbstractC8521xE1.q;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C0556Fi1 c0556Fi1 = new C0556Fi1(context, obtainStyledAttributes);
        AbstractC3941ev2.c(this, context, iArr, attributeSet, obtainStyledAttributes, i);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f0 = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.g0 = findViewById(R.id.search_edit_frame);
        View findViewById = findViewById(R.id.search_plate);
        this.h0 = findViewById;
        View findViewById2 = findViewById(R.id.submit_area);
        this.i0 = findViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.j0 = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.k0 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.l0 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.m0 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.t0 = imageView5;
        findViewById.setBackground(c0556Fi1.k(10));
        findViewById2.setBackground(c0556Fi1.k(14));
        imageView.setImageDrawable(c0556Fi1.k(13));
        imageView2.setImageDrawable(c0556Fi1.k(7));
        imageView3.setImageDrawable(c0556Fi1.k(4));
        imageView4.setImageDrawable(c0556Fi1.k(16));
        imageView5.setImageDrawable(c0556Fi1.k(13));
        this.u0 = c0556Fi1.k(12);
        AbstractC2652Zm2.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.v0 = obtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.w0 = obtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(c2818aR1);
        searchAutoComplete.setOnEditorActionListener(c3820eR1);
        searchAutoComplete.setOnItemClickListener(c4071fR1);
        searchAutoComplete.setOnItemSelectedListener(c6291oJ0);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC3319cR1(this));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.z0 = obtainStyledAttributes.getText(6);
        this.G0 = obtainStyledAttributes.getText(11);
        int i2 = obtainStyledAttributes.getInt(3, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = obtainStyledAttributes.getInt(2, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(obtainStyledAttributes.getBoolean(0, true));
        c0556Fi1.v();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.x0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.y0 = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.n0 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3570dR1(this));
        }
        u(this.C0);
        r();
    }
}
