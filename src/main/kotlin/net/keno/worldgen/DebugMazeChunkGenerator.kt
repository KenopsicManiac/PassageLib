package net.keno.worldgen

import net.keno.worldgen.direction.Direction
import net.minecraft.registry.entry.RegistryEntry
import net.minecraft.util.math.ChunkPos
import net.minecraft.util.math.random.Random
import net.minecraft.world.biome.source.BiomeSource
import net.minecraft.world.chunk.Chunk
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings

class DebugMazeChunkGenerator(biomeSource: BiomeSource,
                              registryEntry: RegistryEntry<ChunkGeneratorSettings>) :
    AbstractMazeChunkGenerator(biomeSource, registryEntry) {

    override fun placePieces(
        chunk: Chunk,
        seed: Long,
        chunkPos: ChunkPos
    ) {
    }
}