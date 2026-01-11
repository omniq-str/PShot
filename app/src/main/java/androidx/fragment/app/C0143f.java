package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.AbstractC0158v;
import androidx.fragment.app.C0143f;
import androidx.fragment.app.b0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k.C0253a;
import t0.AbstractC0646g;
import t0.C0644e;
import t0.C0648i;
import x.C0670a;

/* renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143f extends b0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.f$a */
    static final class a extends b0.b {

        /* renamed from: d, reason: collision with root package name */
        private final b f3092d;

        /* renamed from: androidx.fragment.app.f$a$a, reason: collision with other inner class name */
        public static final class AnimationAnimationListenerC0034a implements Animation.AnimationListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b0.d f3093a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f3094b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f3095c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f3096d;

            AnimationAnimationListenerC0034a(b0.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f3093a = dVar;
                this.f3094b = viewGroup;
                this.f3095c = view;
                this.f3096d = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(ViewGroup viewGroup, View view, a aVar) {
                B0.i.e(viewGroup, "$container");
                B0.i.e(aVar, "this$0");
                viewGroup.endViewTransition(view);
                aVar.h().a().e(aVar);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                B0.i.e(animation, "animation");
                final ViewGroup viewGroup = this.f3094b;
                final View view = this.f3095c;
                final a aVar = this.f3096d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0143f.a.AnimationAnimationListenerC0034a.b(viewGroup, view, aVar);
                    }
                });
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f3093a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                B0.i.e(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                B0.i.e(animation, "animation");
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f3093a + " has reached onAnimationStart.");
                }
            }
        }

        public a(b bVar) {
            B0.i.e(bVar, "animationInfo");
            this.f3092d = bVar;
        }

        @Override // androidx.fragment.app.b0.b
        public void c(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            b0.d dVarA = this.f3092d.a();
            View view = dVarA.h().f2773K;
            view.clearAnimation();
            viewGroup.endViewTransition(view);
            this.f3092d.a().e(this);
            if (J.N0(2)) {
                Log.v("FragmentManager", "Animation from operation " + dVarA + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.b0.b
        public void d(ViewGroup viewGroup) throws Resources.NotFoundException {
            B0.i.e(viewGroup, "container");
            if (this.f3092d.b()) {
                this.f3092d.a().e(this);
                return;
            }
            Context context = viewGroup.getContext();
            b0.d dVarA = this.f3092d.a();
            View view = dVarA.h().f2773K;
            b bVar = this.f3092d;
            B0.i.d(context, "context");
            AbstractC0158v.a aVarC = bVar.c(context);
            if (aVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarC.f3188a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (dVarA.g() != b0.d.b.REMOVED) {
                view.startAnimation(animation);
                this.f3092d.a().e(this);
                return;
            }
            viewGroup.startViewTransition(view);
            AbstractC0158v.b bVar2 = new AbstractC0158v.b(animation, viewGroup, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0034a(dVarA, viewGroup, view, this));
            view.startAnimation(bVar2);
            if (J.N0(2)) {
                Log.v("FragmentManager", "Animation from operation " + dVarA + " has started.");
            }
        }

        public final b h() {
            return this.f3092d;
        }
    }

    /* renamed from: androidx.fragment.app.f$b */
    private static final class b extends C0035f {

        /* renamed from: b, reason: collision with root package name */
        private final boolean f3097b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3098c;

        /* renamed from: d, reason: collision with root package name */
        private AbstractC0158v.a f3099d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(b0.d dVar, boolean z2) {
            super(dVar);
            B0.i.e(dVar, "operation");
            this.f3097b = z2;
        }

        public final AbstractC0158v.a c(Context context) throws Resources.NotFoundException {
            B0.i.e(context, "context");
            if (this.f3098c) {
                return this.f3099d;
            }
            AbstractC0158v.a aVarB = AbstractC0158v.b(context, a().h(), a().g() == b0.d.b.VISIBLE, this.f3097b);
            this.f3099d = aVarB;
            this.f3098c = true;
            return aVarB;
        }
    }

    /* renamed from: androidx.fragment.app.f$c */
    private static final class c extends b0.b {

        /* renamed from: d, reason: collision with root package name */
        private final b f3100d;

        /* renamed from: e, reason: collision with root package name */
        private AnimatorSet f3101e;

        /* renamed from: androidx.fragment.app.f$c$a */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewGroup f3102a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f3103b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f3104c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ b0.d f3105d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f3106e;

            a(ViewGroup viewGroup, View view, boolean z2, b0.d dVar, c cVar) {
                this.f3102a = viewGroup;
                this.f3103b = view;
                this.f3104c = z2;
                this.f3105d = dVar;
                this.f3106e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                B0.i.e(animator, "anim");
                this.f3102a.endViewTransition(this.f3103b);
                if (this.f3104c || this.f3105d.g() == b0.d.b.GONE) {
                    b0.d.b bVarG = this.f3105d.g();
                    View view = this.f3103b;
                    B0.i.d(view, "viewToAnimate");
                    bVarG.d(view, this.f3102a);
                }
                this.f3106e.h().a().e(this.f3106e);
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f3105d + " has ended.");
                }
            }
        }

        public c(b bVar) {
            B0.i.e(bVar, "animatorInfo");
            this.f3100d = bVar;
        }

        @Override // androidx.fragment.app.b0.b
        public boolean b() {
            return true;
        }

        @Override // androidx.fragment.app.b0.b
        public void c(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            AnimatorSet animatorSet = this.f3101e;
            if (animatorSet == null) {
                this.f3100d.a().e(this);
                return;
            }
            b0.d dVarA = this.f3100d.a();
            if (dVarA.m()) {
                e.f3108a.a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (J.N0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animator from operation ");
                sb.append(dVarA);
                sb.append(" has been canceled");
                sb.append(dVarA.m() ? " with seeking." : ".");
                sb.append(' ');
                Log.v("FragmentManager", sb.toString());
            }
        }

        @Override // androidx.fragment.app.b0.b
        public void d(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            b0.d dVarA = this.f3100d.a();
            AnimatorSet animatorSet = this.f3101e;
            if (animatorSet == null) {
                this.f3100d.a().e(this);
                return;
            }
            animatorSet.start();
            if (J.N0(2)) {
                Log.v("FragmentManager", "Animator from operation " + dVarA + " has started.");
            }
        }

        @Override // androidx.fragment.app.b0.b
        public void e(androidx.activity.b bVar, ViewGroup viewGroup) {
            B0.i.e(bVar, "backEvent");
            B0.i.e(viewGroup, "container");
            b0.d dVarA = this.f3100d.a();
            AnimatorSet animatorSet = this.f3101e;
            if (animatorSet == null) {
                this.f3100d.a().e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !dVarA.h().f2806n) {
                return;
            }
            if (J.N0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + dVarA);
            }
            long jA = d.f3107a.a(animatorSet);
            long jA2 = (long) (bVar.a() * jA);
            if (jA2 == 0) {
                jA2 = 1;
            }
            if (jA2 == jA) {
                jA2 = jA - 1;
            }
            if (J.N0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + jA2 + " for Animator " + animatorSet + " on operation " + dVarA);
            }
            e.f3108a.b(animatorSet, jA2);
        }

        @Override // androidx.fragment.app.b0.b
        public void f(ViewGroup viewGroup) throws Resources.NotFoundException {
            B0.i.e(viewGroup, "container");
            if (this.f3100d.b()) {
                return;
            }
            Context context = viewGroup.getContext();
            b bVar = this.f3100d;
            B0.i.d(context, "context");
            AbstractC0158v.a aVarC = bVar.c(context);
            this.f3101e = aVarC != null ? aVarC.f3189b : null;
            b0.d dVarA = this.f3100d.a();
            Fragment fragmentH = dVarA.h();
            boolean z2 = dVarA.g() == b0.d.b.GONE;
            View view = fragmentH.f2773K;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.f3101e;
            if (animatorSet != null) {
                animatorSet.addListener(new a(viewGroup, view, z2, dVarA, this));
            }
            AnimatorSet animatorSet2 = this.f3101e;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        public final b h() {
            return this.f3100d;
        }
    }

    /* renamed from: androidx.fragment.app.f$d */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final d f3107a = new d();

        private d() {
        }

        public final long a(AnimatorSet animatorSet) {
            B0.i.e(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* renamed from: androidx.fragment.app.f$e */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public static final e f3108a = new e();

        private e() {
        }

        public final void a(AnimatorSet animatorSet) {
            B0.i.e(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        public final void b(AnimatorSet animatorSet, long j2) {
            B0.i.e(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(j2);
        }
    }

    /* renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    public static class C0035f {

        /* renamed from: a, reason: collision with root package name */
        private final b0.d f3109a;

        public C0035f(b0.d dVar) {
            B0.i.e(dVar, "operation");
            this.f3109a = dVar;
        }

        public final b0.d a() {
            return this.f3109a;
        }

        public final boolean b() {
            b0.d.b bVar;
            View view = this.f3109a.h().f2773K;
            b0.d.b bVarA = view != null ? b0.d.b.f3076a.a(view) : null;
            b0.d.b bVarG = this.f3109a.g();
            return bVarA == bVarG || !(bVarA == (bVar = b0.d.b.VISIBLE) || bVarG == bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.f$g */
    static final class g extends b0.b {

        /* renamed from: d, reason: collision with root package name */
        private final List f3110d;

        /* renamed from: e, reason: collision with root package name */
        private final b0.d f3111e;

        /* renamed from: f, reason: collision with root package name */
        private final b0.d f3112f;

        /* renamed from: g, reason: collision with root package name */
        private final W f3113g;

        /* renamed from: h, reason: collision with root package name */
        private final Object f3114h;

        /* renamed from: i, reason: collision with root package name */
        private final ArrayList f3115i;

        /* renamed from: j, reason: collision with root package name */
        private final ArrayList f3116j;

        /* renamed from: k, reason: collision with root package name */
        private final C0253a f3117k;

        /* renamed from: l, reason: collision with root package name */
        private final ArrayList f3118l;

        /* renamed from: m, reason: collision with root package name */
        private final ArrayList f3119m;

        /* renamed from: n, reason: collision with root package name */
        private final C0253a f3120n;

        /* renamed from: o, reason: collision with root package name */
        private final C0253a f3121o;

        /* renamed from: p, reason: collision with root package name */
        private final boolean f3122p;

        /* renamed from: q, reason: collision with root package name */
        private final C0670a f3123q;

        /* renamed from: r, reason: collision with root package name */
        private Object f3124r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f3125s;

        /* renamed from: androidx.fragment.app.f$g$a */
        static final class a extends B0.j implements A0.a {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewGroup f3127c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f3128d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f3127c = viewGroup;
                this.f3128d = obj;
            }

            @Override // A0.a
            public /* bridge */ /* synthetic */ Object a() {
                e();
                return C0648i.f7441a;
            }

            public final void e() {
                g.this.v().e(this.f3127c, this.f3128d);
            }
        }

        /* renamed from: androidx.fragment.app.f$g$b */
        static final class b extends B0.j implements A0.a {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewGroup f3130c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f3131d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ B0.l f3132e;

            /* renamed from: androidx.fragment.app.f$g$b$a */
            static final class a extends B0.j implements A0.a {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ g f3133b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ Object f3134c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ ViewGroup f3135d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f3133b = gVar;
                    this.f3134c = obj;
                    this.f3135d = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void h(g gVar, ViewGroup viewGroup) {
                    B0.i.e(gVar, "this$0");
                    B0.i.e(viewGroup, "$container");
                    Iterator it = gVar.w().iterator();
                    while (it.hasNext()) {
                        b0.d dVarA = ((h) it.next()).a();
                        View viewS0 = dVarA.h().s0();
                        if (viewS0 != null) {
                            dVarA.g().d(viewS0, viewGroup);
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void i(g gVar) {
                    B0.i.e(gVar, "this$0");
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "Transition for all operations has completed");
                    }
                    Iterator it = gVar.w().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).a().e(gVar);
                    }
                }

                @Override // A0.a
                public /* bridge */ /* synthetic */ Object a() {
                    g();
                    return C0648i.f7441a;
                }

                public final void g() {
                    List listW = this.f3133b.w();
                    if (listW == null || !listW.isEmpty()) {
                        Iterator it = listW.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).a().m()) {
                                if (J.N0(2)) {
                                    Log.v("FragmentManager", "Completing animating immediately");
                                }
                                C0670a c0670a = new C0670a();
                                W wV = this.f3133b.v();
                                Fragment fragmentH = ((h) this.f3133b.w().get(0)).a().h();
                                Object obj = this.f3134c;
                                final g gVar = this.f3133b;
                                wV.w(fragmentH, obj, c0670a, new Runnable() { // from class: androidx.fragment.app.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C0143f.g.b.a.i(gVar);
                                    }
                                });
                                c0670a.a();
                                return;
                            }
                        }
                    }
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    W wV2 = this.f3133b.v();
                    Object objS = this.f3133b.s();
                    B0.i.b(objS);
                    final g gVar2 = this.f3133b;
                    final ViewGroup viewGroup = this.f3135d;
                    wV2.d(objS, new Runnable() { // from class: androidx.fragment.app.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0143f.g.b.a.h(gVar2, viewGroup);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(ViewGroup viewGroup, Object obj, B0.l lVar) {
                super(0);
                this.f3130c = viewGroup;
                this.f3131d = obj;
                this.f3132e = lVar;
            }

            @Override // A0.a
            public /* bridge */ /* synthetic */ Object a() {
                e();
                return C0648i.f7441a;
            }

            public final void e() {
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                }
                g gVar = g.this;
                gVar.C(gVar.v().j(this.f3130c, this.f3131d));
                if (g.this.s() == null) {
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "TransitionSeekController was not created.");
                    }
                    g.this.D(true);
                    return;
                }
                this.f3132e.f125a = new a(g.this, this.f3131d, this.f3130c);
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.t() + " to " + g.this.u());
                }
            }
        }

        public g(List list, b0.d dVar, b0.d dVar2, W w2, Object obj, ArrayList arrayList, ArrayList arrayList2, C0253a c0253a, ArrayList arrayList3, ArrayList arrayList4, C0253a c0253a2, C0253a c0253a3, boolean z2) {
            B0.i.e(list, "transitionInfos");
            B0.i.e(w2, "transitionImpl");
            B0.i.e(arrayList, "sharedElementFirstOutViews");
            B0.i.e(arrayList2, "sharedElementLastInViews");
            B0.i.e(c0253a, "sharedElementNameMapping");
            B0.i.e(arrayList3, "enteringNames");
            B0.i.e(arrayList4, "exitingNames");
            B0.i.e(c0253a2, "firstOutViews");
            B0.i.e(c0253a3, "lastInViews");
            this.f3110d = list;
            this.f3111e = dVar;
            this.f3112f = dVar2;
            this.f3113g = w2;
            this.f3114h = obj;
            this.f3115i = arrayList;
            this.f3116j = arrayList2;
            this.f3117k = c0253a;
            this.f3118l = arrayList3;
            this.f3119m = arrayList4;
            this.f3120n = c0253a2;
            this.f3121o = c0253a3;
            this.f3122p = z2;
            this.f3123q = new C0670a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(b0.d dVar, g gVar) {
            B0.i.e(dVar, "$operation");
            B0.i.e(gVar, "this$0");
            if (J.N0(2)) {
                Log.v("FragmentManager", "Transition for operation " + dVar + " has completed");
            }
            dVar.e(gVar);
        }

        private final void B(ArrayList arrayList, ViewGroup viewGroup, A0.a aVar) {
            U.d(arrayList, 4);
            ArrayList arrayListQ = this.f3113g.q(this.f3116j);
            if (J.N0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                Iterator it = this.f3115i.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    B0.i.d(next, "sharedElementFirstOutViews");
                    View view = (View) next;
                    Log.v("FragmentManager", "View: " + view + " Name: " + B.L.s(view));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                Iterator it2 = this.f3116j.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    B0.i.d(next2, "sharedElementLastInViews");
                    View view2 = (View) next2;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + B.L.s(view2));
                }
            }
            aVar.a();
            this.f3113g.y(viewGroup, this.f3115i, this.f3116j, arrayListQ, this.f3117k);
            U.d(arrayList, 0);
            this.f3113g.A(this.f3114h, this.f3115i, this.f3116j);
        }

        private final void n(ArrayList arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (B.S.e(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    B0.i.d(childAt, "child");
                    n(arrayList, childAt);
                }
            }
        }

        private final C0644e o(ViewGroup viewGroup, b0.d dVar, final b0.d dVar2) {
            final b0.d dVar3 = dVar;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator it = this.f3110d.iterator();
            boolean z2 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (((h) it.next()).g() && dVar2 != null && dVar3 != null && !this.f3117k.isEmpty() && this.f3114h != null) {
                    U.a(dVar.h(), dVar2.h(), this.f3122p, this.f3120n, true);
                    B.G.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0143f.g.p(dVar3, dVar2, this);
                        }
                    });
                    this.f3115i.addAll(this.f3120n.values());
                    if (!this.f3119m.isEmpty()) {
                        Object obj = this.f3119m.get(0);
                        B0.i.d(obj, "exitingNames[0]");
                        view2 = (View) this.f3120n.get((String) obj);
                        this.f3113g.v(this.f3114h, view2);
                    }
                    this.f3116j.addAll(this.f3121o.values());
                    if (!this.f3118l.isEmpty()) {
                        Object obj2 = this.f3118l.get(0);
                        B0.i.d(obj2, "enteringNames[0]");
                        final View view3 = (View) this.f3121o.get((String) obj2);
                        if (view3 != null) {
                            final W w2 = this.f3113g;
                            B.G.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0143f.g.q(w2, view3, rect);
                                }
                            });
                            z2 = true;
                        }
                    }
                    this.f3113g.z(this.f3114h, view, this.f3115i);
                    W w3 = this.f3113g;
                    Object obj3 = this.f3114h;
                    w3.s(obj3, null, null, null, null, obj3, this.f3116j);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.f3110d.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                h hVar = (h) it2.next();
                b0.d dVarA = hVar.a();
                Iterator it3 = it2;
                Object objH = this.f3113g.h(hVar.f());
                if (objH != null) {
                    final ArrayList arrayList2 = new ArrayList();
                    Object obj4 = objP2;
                    View view4 = dVarA.h().f2773K;
                    Object obj5 = objP;
                    B0.i.d(view4, "operation.fragment.mView");
                    n(arrayList2, view4);
                    if (this.f3114h != null && (dVarA == dVar2 || dVarA == dVar3)) {
                        if (dVarA == dVar2) {
                            arrayList2.removeAll(u0.k.t(this.f3115i));
                        } else {
                            arrayList2.removeAll(u0.k.t(this.f3116j));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.f3113g.a(objH, view);
                    } else {
                        this.f3113g.b(objH, arrayList2);
                        this.f3113g.s(objH, objH, arrayList2, null, null, null, null);
                        if (dVarA.g() == b0.d.b.GONE) {
                            dVarA.q(false);
                            ArrayList arrayList3 = new ArrayList(arrayList2);
                            arrayList3.remove(dVarA.h().f2773K);
                            this.f3113g.r(objH, dVarA.h().f2773K, arrayList3);
                            B.G.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0143f.g.r(arrayList2);
                                }
                            });
                        }
                    }
                    if (dVarA.g() == b0.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z2) {
                            this.f3113g.u(objH, rect);
                        }
                        if (J.N0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                B0.i.d(next, "transitioningViews");
                                Log.v("FragmentManager", "View: " + ((View) next));
                            }
                        }
                    } else {
                        this.f3113g.v(objH, view2);
                        if (J.N0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            Iterator it5 = arrayList2.iterator();
                            while (it5.hasNext()) {
                                Object next2 = it5.next();
                                B0.i.d(next2, "transitioningViews");
                                Log.v("FragmentManager", "View: " + ((View) next2));
                            }
                        }
                    }
                    if (hVar.h()) {
                        objP = this.f3113g.p(obj5, objH, null);
                        dVar3 = dVar;
                        it2 = it3;
                        objP2 = obj4;
                    } else {
                        objP = obj5;
                        objP2 = this.f3113g.p(obj4, objH, null);
                        dVar3 = dVar;
                        it2 = it3;
                    }
                } else {
                    dVar3 = dVar;
                    it2 = it3;
                }
            }
            Object objO = this.f3113g.o(objP, objP2, this.f3114h);
            if (J.N0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objO + " for container " + viewGroup);
            }
            return new C0644e(arrayList, objO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(b0.d dVar, b0.d dVar2, g gVar) {
            B0.i.e(gVar, "this$0");
            U.a(dVar.h(), dVar2.h(), gVar.f3122p, gVar.f3121o, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(W w2, View view, Rect rect) {
            B0.i.e(w2, "$impl");
            B0.i.e(rect, "$lastInEpicenterRect");
            w2.k(view, rect);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ArrayList arrayList) {
            B0.i.e(arrayList, "$transitioningViews");
            U.d(arrayList, 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(b0.d dVar, g gVar) {
            B0.i.e(dVar, "$operation");
            B0.i.e(gVar, "this$0");
            if (J.N0(2)) {
                Log.v("FragmentManager", "Transition for operation " + dVar + " has completed");
            }
            dVar.e(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(B0.l lVar) {
            B0.i.e(lVar, "$seekCancelLambda");
            A0.a aVar = (A0.a) lVar.f125a;
            if (aVar != null) {
                aVar.a();
            }
        }

        public final void C(Object obj) {
            this.f3124r = obj;
        }

        public final void D(boolean z2) {
            this.f3125s = z2;
        }

        @Override // androidx.fragment.app.b0.b
        public boolean b() {
            Object obj;
            if (this.f3113g.m()) {
                List<h> list = this.f3110d;
                if (list != null && list.isEmpty()) {
                    obj = this.f3114h;
                    if (obj != null) {
                    }
                    return true;
                }
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.f() == null || !this.f3113g.n(hVar.f())) {
                        break;
                    }
                }
                obj = this.f3114h;
                if (obj != null || this.f3113g.n(obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.fragment.app.b0.b
        public void c(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            this.f3123q.a();
        }

        @Override // androidx.fragment.app.b0.b
        public void d(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            if (!viewGroup.isLaidOut() || this.f3125s) {
                for (h hVar : this.f3110d) {
                    b0.d dVarA = hVar.a();
                    if (J.N0(2)) {
                        if (this.f3125s) {
                            Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + dVarA);
                        } else {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + dVarA);
                        }
                    }
                    hVar.a().e(this);
                }
                this.f3125s = false;
                return;
            }
            Object obj = this.f3124r;
            if (obj != null) {
                W w2 = this.f3113g;
                B0.i.b(obj);
                w2.c(obj);
                if (J.N0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.f3111e + " to " + this.f3112f);
                    return;
                }
                return;
            }
            C0644e c0644eO = o(viewGroup, this.f3112f, this.f3111e);
            ArrayList arrayList = (ArrayList) c0644eO.a();
            Object objD = c0644eO.d();
            List list = this.f3110d;
            ArrayList<b0.d> arrayList2 = new ArrayList(u0.k.h(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((h) it.next()).a());
            }
            for (final b0.d dVar : arrayList2) {
                this.f3113g.w(dVar.h(), objD, this.f3123q, new Runnable() { // from class: androidx.fragment.app.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0143f.g.y(dVar, this);
                    }
                });
            }
            B(arrayList, viewGroup, new a(viewGroup, objD));
            if (J.N0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.f3111e + " to " + this.f3112f);
            }
        }

        @Override // androidx.fragment.app.b0.b
        public void e(androidx.activity.b bVar, ViewGroup viewGroup) {
            B0.i.e(bVar, "backEvent");
            B0.i.e(viewGroup, "container");
            Object obj = this.f3124r;
            if (obj != null) {
                this.f3113g.t(obj, bVar.a());
            }
        }

        @Override // androidx.fragment.app.b0.b
        public void f(ViewGroup viewGroup) {
            B0.i.e(viewGroup, "container");
            if (!viewGroup.isLaidOut()) {
                Iterator it = this.f3110d.iterator();
                while (it.hasNext()) {
                    b0.d dVarA = ((h) it.next()).a();
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + dVarA);
                    }
                }
                return;
            }
            if (x() && this.f3114h != null && !b()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.f3114h + " between " + this.f3111e + " and " + this.f3112f + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (b() && x()) {
                final B0.l lVar = new B0.l();
                C0644e c0644eO = o(viewGroup, this.f3112f, this.f3111e);
                ArrayList arrayList = (ArrayList) c0644eO.a();
                Object objD = c0644eO.d();
                List list = this.f3110d;
                ArrayList<b0.d> arrayList2 = new ArrayList(u0.k.h(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((h) it2.next()).a());
                }
                for (final b0.d dVar : arrayList2) {
                    this.f3113g.x(dVar.h(), objD, this.f3123q, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0143f.g.z(lVar);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0143f.g.A(dVar, this);
                        }
                    });
                }
                B(arrayList, viewGroup, new b(viewGroup, objD, lVar));
            }
        }

        public final Object s() {
            return this.f3124r;
        }

        public final b0.d t() {
            return this.f3111e;
        }

        public final b0.d u() {
            return this.f3112f;
        }

        public final W v() {
            return this.f3113g;
        }

        public final List w() {
            return this.f3110d;
        }

        public final boolean x() {
            List list = this.f3110d;
            if (list != null && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).a().h().f2806n) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: androidx.fragment.app.f$h */
    private static final class h extends C0035f {

        /* renamed from: b, reason: collision with root package name */
        private final Object f3136b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f3137c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f3138d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(b0.d dVar, boolean z2, boolean z3) {
            Object objL0;
            super(dVar);
            B0.i.e(dVar, "operation");
            b0.d.b bVarG = dVar.g();
            b0.d.b bVar = b0.d.b.VISIBLE;
            if (bVarG == bVar) {
                Fragment fragmentH = dVar.h();
                objL0 = z2 ? fragmentH.j0() : fragmentH.S();
            } else {
                Fragment fragmentH2 = dVar.h();
                objL0 = z2 ? fragmentH2.l0() : fragmentH2.V();
            }
            this.f3136b = objL0;
            this.f3137c = dVar.g() == bVar ? z2 ? dVar.h().M() : dVar.h().L() : true;
            this.f3138d = z3 ? z2 ? dVar.h().n0() : dVar.h().m0() : null;
        }

        private final W d(Object obj) {
            if (obj == null) {
                return null;
            }
            W w2 = U.f2997b;
            if (w2 != null && w2.g(obj)) {
                return w2;
            }
            W w3 = U.f2998c;
            if (w3 != null && w3.g(obj)) {
                return w3;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + a().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final W c() {
            W wD = d(this.f3136b);
            W wD2 = d(this.f3138d);
            if (wD == null || wD2 == null || wD == wD2) {
                return wD == null ? wD2 : wD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + a().h() + " returned Transition " + this.f3136b + " which uses a different Transition  type than its shared element transition " + this.f3138d).toString());
        }

        public final Object e() {
            return this.f3138d;
        }

        public final Object f() {
            return this.f3136b;
        }

        public final boolean g() {
            return this.f3138d != null;
        }

        public final boolean h() {
            return this.f3137c;
        }
    }

    /* renamed from: androidx.fragment.app.f$i */
    static final class i extends B0.j implements A0.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Collection f3139b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Collection collection) {
            super(1);
            this.f3139b = collection;
        }

        @Override // A0.l
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final Boolean d(Map.Entry entry) {
            B0.i.e(entry, "entry");
            return Boolean.valueOf(u0.k.l(this.f3139b, B.L.s((View) entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0143f(ViewGroup viewGroup) {
        super(viewGroup);
        B0.i.e(viewGroup, "container");
    }

    private final void F(List list) throws Resources.NotFoundException {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u0.k.i(arrayList2, ((b) it.next()).a().f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Iterator it2 = list.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            Context context = t().getContext();
            b0.d dVarA = bVar.a();
            B0.i.d(context, "context");
            AbstractC0158v.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.f3189b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragmentH = dVarA.h();
                    if (dVarA.f().isEmpty()) {
                        if (dVarA.g() == b0.d.b.GONE) {
                            dVarA.q(false);
                        }
                        dVarA.b(new c(bVar));
                        z2 = true;
                    } else if (J.N0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragmentH + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            b0.d dVarA2 = bVar2.a();
            Fragment fragmentH2 = dVarA2.h();
            if (zIsEmpty) {
                if (!z2) {
                    dVarA2.b(new a(bVar2));
                } else if (J.N0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentH2 + " as Animations cannot run alongside Animators.");
                }
            } else if (J.N0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragmentH2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(C0143f c0143f, b0.d dVar) {
        B0.i.e(c0143f, "this$0");
        B0.i.e(dVar, "$operation");
        c0143f.c(dVar);
    }

    private final void H(List list, boolean z2, b0.d dVar, b0.d dVar2) {
        Object objB;
        W w2;
        Iterator it;
        C0644e c0644eA;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((h) obj).b()) {
                arrayList.add(obj);
            }
        }
        ArrayList<h> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((h) obj2).c() != null) {
                arrayList2.add(obj2);
            }
        }
        W w3 = null;
        for (h hVar : arrayList2) {
            W wC = hVar.c();
            if (w3 != null && wC != w3) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.a().h() + " returned Transition " + hVar.f() + " which uses a different Transition type than other Fragments.").toString());
            }
            w3 = wC;
        }
        if (w3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        C0253a c0253a = new C0253a();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        C0253a c0253a2 = new C0253a();
        C0253a c0253a3 = new C0253a();
        Iterator it2 = arrayList2.iterator();
        ArrayList arrayListP0 = arrayList5;
        ArrayList arrayListO0 = arrayList6;
        loop3: while (true) {
            objB = null;
            while (it2.hasNext()) {
                h hVar2 = (h) it2.next();
                if (hVar2.g() && dVar != null && dVar2 != null) {
                    objB = w3.B(w3.h(hVar2.e()));
                    arrayListO0 = dVar2.h().o0();
                    B0.i.d(arrayListO0, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList arrayListO02 = dVar.h().o0();
                    B0.i.d(arrayListO02, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList arrayListP02 = dVar.h().p0();
                    B0.i.d(arrayListP02, "firstOut.fragment.sharedElementTargetNames");
                    int size = arrayListP02.size();
                    it = it2;
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = size;
                        int iIndexOf = arrayListO0.indexOf(arrayListP02.get(i2));
                        ArrayList arrayList7 = arrayListP02;
                        if (iIndexOf != -1) {
                            arrayListO0.set(iIndexOf, arrayListO02.get(i2));
                        }
                        i2++;
                        size = i3;
                        arrayListP02 = arrayList7;
                    }
                    arrayListP0 = dVar2.h().p0();
                    B0.i.d(arrayListP0, "lastIn.fragment.sharedElementTargetNames");
                    if (z2) {
                        dVar.h().T();
                        dVar2.h().W();
                        c0644eA = AbstractC0646g.a(null, null);
                    } else {
                        dVar.h().W();
                        dVar2.h().T();
                        c0644eA = AbstractC0646g.a(null, null);
                    }
                    android.support.v4.media.session.b.a(c0644eA.a());
                    android.support.v4.media.session.b.a(c0644eA.d());
                    int size2 = arrayListO0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj3 = arrayListO0.get(i4);
                        int i5 = size2;
                        B0.i.d(obj3, "exitingNames[i]");
                        Object obj4 = arrayListP0.get(i4);
                        B0.i.d(obj4, "enteringNames[i]");
                        c0253a.put((String) obj3, (String) obj4);
                        i4++;
                        size2 = i5;
                        w3 = w3;
                    }
                    w2 = w3;
                    if (J.N0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        for (Iterator it3 = arrayListP0.iterator(); it3.hasNext(); it3 = it3) {
                            Log.v("FragmentManager", "Name: " + ((String) it3.next()));
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        for (Iterator it4 = arrayListO0.iterator(); it4.hasNext(); it4 = it4) {
                            Log.v("FragmentManager", "Name: " + ((String) it4.next()));
                        }
                    }
                    View view = dVar.h().f2773K;
                    B0.i.d(view, "firstOut.fragment.mView");
                    I(c0253a2, view);
                    c0253a2.m(arrayListO0);
                    c0253a.m(c0253a2.keySet());
                    View view2 = dVar2.h().f2773K;
                    B0.i.d(view2, "lastIn.fragment.mView");
                    I(c0253a3, view2);
                    c0253a3.m(arrayListP0);
                    c0253a3.m(c0253a.values());
                    U.c(c0253a, c0253a3);
                    Collection collectionKeySet = c0253a.keySet();
                    B0.i.d(collectionKeySet, "sharedElementNameMapping.keys");
                    J(c0253a2, collectionKeySet);
                    Collection collectionValues = c0253a.values();
                    B0.i.d(collectionValues, "sharedElementNameMapping.values");
                    J(c0253a3, collectionValues);
                    if (c0253a.isEmpty()) {
                        break;
                    }
                } else {
                    w2 = w3;
                    it = it2;
                }
                it2 = it;
                w3 = w2;
            }
            Log.i("FragmentManager", "Ignoring shared elements transition " + objB + " between " + dVar + " and " + dVar2 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
            arrayList3.clear();
            arrayList4.clear();
            it2 = it;
            w3 = w2;
        }
        W w4 = w3;
        if (objB == null) {
            if (arrayList2.isEmpty()) {
                return;
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (((h) it5.next()).f() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList2, dVar, dVar2, w4, objB, arrayList3, arrayList4, c0253a, arrayListP0, arrayListO0, c0253a2, c0253a3, z2);
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            ((h) it6.next()).a().b(gVar);
        }
    }

    private final void I(Map map, View view) {
        String strS = B.L.s(view);
        if (strS != null) {
            map.put(strS, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    B0.i.d(childAt, "child");
                    I(map, childAt);
                }
            }
        }
    }

    private final void J(C0253a c0253a, Collection collection) {
        Set setEntrySet = c0253a.entrySet();
        B0.i.d(setEntrySet, "entries");
        u0.k.k(setEntrySet, new i(collection));
    }

    private final void K(List list) {
        Fragment fragmentH = ((b0.d) u0.k.o(list)).h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b0.d dVar = (b0.d) it.next();
            dVar.h().f2776N.f2828c = fragmentH.f2776N.f2828c;
            dVar.h().f2776N.f2829d = fragmentH.f2776N.f2829d;
            dVar.h().f2776N.f2830e = fragmentH.f2776N.f2830e;
            dVar.h().f2776N.f2831f = fragmentH.f2776N.f2831f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    @Override // androidx.fragment.app.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.List r11, boolean r12) throws android.content.res.Resources.NotFoundException {
        /*
            r10 = this;
            java.lang.String r0 = "operations"
            B0.i.e(r11, r0)
            r0 = 2
            boolean r1 = androidx.fragment.app.J.N0(r0)
            java.lang.String r2 = "FragmentManager"
            if (r1 == 0) goto L13
            java.lang.String r1 = "Collecting Effects"
            android.util.Log.v(r2, r1)
        L13:
            java.util.Iterator r1 = r11.iterator()
        L17:
            boolean r3 = r1.hasNext()
            r4 = 0
            java.lang.String r5 = "operation.fragment.mView"
            if (r3 == 0) goto L41
            java.lang.Object r3 = r1.next()
            r6 = r3
            androidx.fragment.app.b0$d r6 = (androidx.fragment.app.b0.d) r6
            androidx.fragment.app.b0$d$b$a r7 = androidx.fragment.app.b0.d.b.f3076a
            androidx.fragment.app.Fragment r8 = r6.h()
            android.view.View r8 = r8.f2773K
            B0.i.d(r8, r5)
            androidx.fragment.app.b0$d$b r7 = r7.a(r8)
            androidx.fragment.app.b0$d$b r8 = androidx.fragment.app.b0.d.b.VISIBLE
            if (r7 != r8) goto L17
            androidx.fragment.app.b0$d$b r6 = r6.g()
            if (r6 == r8) goto L17
            goto L42
        L41:
            r3 = r4
        L42:
            androidx.fragment.app.b0$d r3 = (androidx.fragment.app.b0.d) r3
            int r1 = r11.size()
            java.util.ListIterator r1 = r11.listIterator(r1)
        L4c:
            boolean r6 = r1.hasPrevious()
            if (r6 == 0) goto L73
            java.lang.Object r6 = r1.previous()
            r7 = r6
            androidx.fragment.app.b0$d r7 = (androidx.fragment.app.b0.d) r7
            androidx.fragment.app.b0$d$b$a r8 = androidx.fragment.app.b0.d.b.f3076a
            androidx.fragment.app.Fragment r9 = r7.h()
            android.view.View r9 = r9.f2773K
            B0.i.d(r9, r5)
            androidx.fragment.app.b0$d$b r8 = r8.a(r9)
            androidx.fragment.app.b0$d$b r9 = androidx.fragment.app.b0.d.b.VISIBLE
            if (r8 == r9) goto L4c
            androidx.fragment.app.b0$d$b r7 = r7.g()
            if (r7 != r9) goto L4c
            r4 = r6
        L73:
            androidx.fragment.app.b0$d r4 = (androidx.fragment.app.b0.d) r4
            boolean r0 = androidx.fragment.app.J.N0(r0)
            if (r0 == 0) goto L97
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Executing operations from "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = " to "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r2, r0)
        L97:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r10.K(r11)
            java.util.Iterator r11 = r11.iterator()
        La8:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Ld8
            java.lang.Object r2 = r11.next()
            androidx.fragment.app.b0$d r2 = (androidx.fragment.app.b0.d) r2
            androidx.fragment.app.f$b r5 = new androidx.fragment.app.f$b
            r5.<init>(r2, r12)
            r0.add(r5)
            androidx.fragment.app.f$h r5 = new androidx.fragment.app.f$h
            r6 = 0
            r7 = 1
            if (r12 == 0) goto Lc6
            if (r2 != r3) goto Lc9
        Lc4:
            r6 = r7
            goto Lc9
        Lc6:
            if (r2 != r4) goto Lc9
            goto Lc4
        Lc9:
            r5.<init>(r2, r12, r6)
            r1.add(r5)
            androidx.fragment.app.d r5 = new androidx.fragment.app.d
            r5.<init>()
            r2.a(r5)
            goto La8
        Ld8:
            r10.H(r1, r12, r3, r4)
            r10.F(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0143f.d(java.util.List, boolean):void");
    }
}
