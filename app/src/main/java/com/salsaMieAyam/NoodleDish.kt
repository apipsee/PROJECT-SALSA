package com.salsaMieAyam

/**
 * Data model for a noodle dish
 * Contains basic information about each dish for display
 */
data class NoodleDish(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val imageResource: Int  // Android drawable resource ID
)

/**
 * Repository that provides sample noodle dishes
 * In a real app, this would fetch from a database or API
 */
object DishRepository {
    fun getDishes(): List<NoodleDish> {
        return listOf(
            NoodleDish(
                id = 1,
                name = "Mie Ayam Kuning",
                price = 20000.0,
                description = "Mie ayam kuning yang lezat dengan bumbu khas, dikombinasikan dengan telur, daging ayam yang empuk, dan sayuran segar. Disajikan dengan kuah kaldu ayam yang gurih dan menggugah selera.",
                imageResource = R.drawable.dish_1
            ),
            NoodleDish(
                id = 2,
                name = "Mie Ayam Pedas",
                price = 22000.0,
                description = "Mie ayam yang pedas dengan cabe rawit dan sambal istimewa. Cocok untuk Anda yang menyukai makanan yang menggigit. Dilengkapi dengan potongan daging ayam, bakso, dan telur rebus yang menambah kelezatan.",
                imageResource = R.drawable.dish_2
            ),
            NoodleDish(
                id = 3,
                name = "Mie Ayam Kuah",
                price = 21000.0,
                description = "Mie ayam dengan kuah yang kaya rasa, dibuat dari kaldu ayam pilihan yang disimak lama. Topping lengkap dengan ayam, telur, bakso, dan sayuran yang segar dan bergizi.",
                imageResource = R.drawable.dish_3
            ),
            NoodleDish(
                id = 4,
                name = "Mie Ayam Goreng",
                price = 23000.0,
                description = "Mie goreng dengan bumbu khas yang nikmat. Digoreng dengan minyak aromatik, daging ayam, telur, sayuran, dan kecap manis. Tekstur mie yang renyah dan tidak terlalu berminyak menjadi keunggulan hidangan ini.",
                imageResource = R.drawable.dish_4
            ),
            NoodleDish(
                id = 5,
                name = "Mie Ayam Special",
                price = 25000.0,
                description = "Mie ayam spesial kami dengan menu premium. Menggunakan bahan-bahan pilihan terbaik termasuk ayam organik, telur bebek, bakso premium, dan sayuran organik. Bumbu rahasia yang tidak akan Anda temukan di tempat lain membuat hidangan ini istimewa.",
                imageResource = R.drawable.dish_5
            )
        )
    }

    fun getDishById(id: Int): NoodleDish? {
        return getDishes().find { it.id == id }
    }
}
