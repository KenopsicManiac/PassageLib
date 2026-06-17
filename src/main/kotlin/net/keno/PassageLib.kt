package net.keno

import net.fabricmc.api.ModInitializer
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object PassageLib : ModInitializer {
	@JvmStatic
	val MODID: String = "passagelib"
	@JvmStatic
	val logger: Logger = LoggerFactory.getLogger(MODID)

	override fun onInitialize() {
	}
}