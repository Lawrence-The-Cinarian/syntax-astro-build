package syn.astro.build

import android.content.res.Resources
import syn.astro.build.R
import com.rk.file.FileType
import com.rk.icons.Icon

class AstroFileType(resources: Resources) : FileType {
    override val extensions = listOf("blood")
    override val textmateScope = "source.blood"
    override val name = "blood"
    override val title = "Blood"
    override val icon = Icon.ExternalResourceIcon(R.drawable.astro, resources)
}
