package top.hookvip.wxtablet.entry

import android.content.Intent
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
import com.highcapable.yukihookapi.hook.factory.method
import com.highcapable.yukihookapi.hook.log.YLog

object TinkerHooker : YukiBaseHooker() {

    private const val ERROR_LOAD_PATCH_INFO_NOT_EXIST = -3
    private const val INTENT_RETURN_CODE = "intent_return_code"
    private const val INTENT_PATCH_COST_TIME = "intent_patch_cost_time"

    override fun onHook() {
        val tinkerApplication = "com.tencent.tinker.loader.app.TinkerApplication".toClassOrNull() ?: return

        "com.tencent.tinker.loader.TinkerLoader".toClassOrNull()?.method {
            name("tryLoad")
            param(tinkerApplication)
        }?.hook {
            before {
                YLog.warn("TinkerLoader.tryLoad -> disable tinker hotfix patch")
                result = Intent().apply {
                    putExtra(INTENT_RETURN_CODE, ERROR_LOAD_PATCH_INFO_NOT_EXIST)
                    putExtra(INTENT_PATCH_COST_TIME, 0L)
                }
            }
        }
    }
}
