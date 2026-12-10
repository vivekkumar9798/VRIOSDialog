package io.github.vivekkumar9798.iosdialog.lifecycle

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner

internal class DialogLifecycleGuard(
    private val context: Context,
    private val explicitOwner: LifecycleOwner?,
    private val onHostDestroyed: () -> Unit,
) : DefaultLifecycleObserver {

    private var attachedOwner: LifecycleOwner? = null

    fun canShow(): Boolean {
        val activity = context.findActivity()
        if (activity != null && (activity.isFinishing || activity.isDestroyed)) return false
        val owner = explicitOwner ?: context.findLifecycleOwner() ?: return true
        return owner.lifecycle.currentState != Lifecycle.State.DESTROYED
    }

    fun attach() {
        val owner = explicitOwner ?: context.findLifecycleOwner() ?: return
        if (attachedOwner === owner) return
        detach()
        owner.lifecycle.addObserver(this)
        attachedOwner = owner
    }

    fun detach() {
        attachedOwner?.lifecycle?.removeObserver(this)
        attachedOwner = null
    }

    override fun onDestroy(owner: LifecycleOwner) {
        detach()
        onHostDestroyed()
    }
}

internal fun Context.findActivity(): Activity? {
    var current: Context? = this
    while (current != null) {
        if (current is Activity) return current
        current = (current as? ContextWrapper)?.baseContext
    }
    return null
}

internal fun Context.findLifecycleOwner(): LifecycleOwner? {
    var current: Context? = this
    while (current != null) {
        if (current is LifecycleOwner) return current
        current = (current as? ContextWrapper)?.baseContext
    }
    return null
}
