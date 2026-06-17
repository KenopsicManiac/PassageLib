package net.keno.worldgen

import net.keno.mixin.ChunkAccessor
import net.keno.mixin.StructureAccessorAccessor
import net.keno.worldgen.direction.Direction
import net.minecraft.registry.entry.RegistryEntry
import net.minecraft.util.math.ChunkPos
import net.minecraft.world.World
import net.minecraft.world.biome.source.BiomeSource
import net.minecraft.world.chunk.Chunk
import net.minecraft.world.gen.StructureAccessor
import net.minecraft.world.gen.chunk.Blender
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings
import net.minecraft.world.gen.chunk.NoiseChunkGenerator
import net.minecraft.world.gen.noise.NoiseConfig
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor

abstract class AbstractMazeChunkGenerator : NoiseChunkGenerator {
    constructor(biomeSource: BiomeSource, registryEntry: RegistryEntry<ChunkGeneratorSettings>): super(biomeSource, registryEntry)

    override fun populateNoise(
        executor: Executor?,
        blender: Blender?,
        noiseConfig: NoiseConfig?,
        structureAccessor: StructureAccessor,
        chunk: Chunk?
    ): CompletableFuture<Chunk?> {
        val pos: ChunkPos = chunk!!.pos
        val seed: Long = getWorldSeed(structureAccessor)

        placePieces(chunk, seed,pos)

        return CompletableFuture.supplyAsync({chunk}, executor)
    }

    fun getWorldSeed(structureAccessor: StructureAccessor): Long {
        val server = (structureAccessor as StructureAccessorAccessor).`passagelib$getWorld`().server
        return server!!.getWorld(World.OVERWORLD)!!.seed
    }

    abstract fun placePieces(chunk: Chunk, seed: Long, chunkPos: ChunkPos)

    fun getChunkPos(chunk: Chunk?): ChunkPos {
        return (chunk as ChunkAccessor).`passagelib$getChunkPos`()
    }
}