package com.example.periodicgame

import android.os.Bundle
import android.os.CountDownTimer
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.periodicgame.databinding.FragmentElementDetailsBinding

class ElementDetailsFragment : Fragment() {
    private lateinit var binding: FragmentElementDetailsBinding
    private var currentElementIndex = 0
    private lateinit var elements: List<Element>


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentElementDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadElements()
        showElement(currentElementIndex)
        setupNavigation()
    }

    private fun loadElements() {
        elements = listOf(
            // List of elements as previously defined...
            Element("Hydrogen", "H", "1", "Most abundant element in the universe, used in fuel cells"),
            Element("Helium", "He", "2", "Lighter-than-air gas used in balloons and cryogenics"),
            Element("Lithium", "Li", "3", "Used in rechargeable batteries and mood-stabilizing drugs"),
            Element("Beryllium", "Be", "4", "Used in aerospace materials for its high stiffness"),
            Element("Boron", "B", "5", "Used in glassmaking, detergents, and as an insecticide"),
            Element("Carbon", "C", "6", "Basis of organic chemistry, used in plastics, fuels, and many other compounds"),
            Element("Nitrogen", "N", "7", "Used to make fertilizers, nylon, dyes, and explosives"),
            Element("Oxygen", "O", "8", "Essential for respiration, used in medical applications, welding, and steelmaking"),
            Element("Fluorine", "F", "9", "Used in toothpaste, refrigerants, and anti-corrosive agents"),
            Element("Neon", "Ne", "10", "Used in neon signs and high-voltage indicators"),
            Element("Sodium", "Na", "11", "Used in table salt, important for body's nerve and muscle function"),
            Element("Magnesium", "Mg", "12", "Used in aircraft construction, fireworks, and as a dietary supplement"),
            Element("Aluminum", "Al", "13", "Used in aircraft manufacture, packaging, and construction"),
            Element("Silicon", "Si", "14", "Used in semiconductors and computer chips"),
            Element("Phosphorus", "P", "15", "Used in fertilizers, detergents, and incendiary devices"),
            Element("Sulfur", "S", "16", "Used in fertilizers, gunpowder, and matches"),
            Element("Chlorine", "Cl", "17", "Used in disinfection and making PVC"),
            Element("Argon", "Ar", "18", "Used in lighting and welding"),
            Element("Potassium", "K", "19", "Essential for life, used in fertilizers and as a salt substitute"),
            Element("Calcium", "Ca", "20", "Used in cement, glass, as a biologically essential element in bones"),
            Element("Scandium", "Sc", "21", "Used in aerospace components and additive manufacturing"),
            Element("Titanium", "Ti", "22", "Used in aerospace applications, prosthetics, and paint"),
            Element("Vanadium", "V", "23", "Strengthens steel alloys used in tools and construction"),
            Element("Chromium", "Cr", "24", "Used in stainless steel, dyes, and pigments"),
            Element("Manganese", "Mn", "25", "Used to improve hardness and stiffness in steel"),
            Element("Iron", "Fe", "26", "Main component of steel, extensively used in construction and manufacturing"),
            Element("Cobalt", "Co", "27", "Used in batteries and superalloys"),
            Element("Nickel", "Ni", "28", "Used in stainless steel, coins, and rechargeable batteries"),
            Element("Copper", "Cu", "29", "Used in electrical wiring, plumbing, and cookware"),
            Element("Zinc", "Zn", "30", "Used to galvanize other metals, prevent rusting, in alloys like brass"),
            Element("Gallium", "Ga", "31", "Used in semiconductors and light-emitting diodes"),
            Element("Germanium", "Ge", "32", "Used in semiconductors and fiber optics"),
            Element("Arsenic", "As", "33", "Historically used in pesticides, now used in semiconductors"),
            Element("Selenium", "Se", "34", "Used in photocopiers, glassmaking, and as a dietary supplement"),
            Element("Bromine", "Br", "35", "Used in flame retardants, photography, and medications"),
            Element("Krypton", "Kr", "36", "Used in lighting and photography"),
            Element("Rubidium", "Rb", "37", "Used in research, GPS systems"),
            Element("Strontium", "Sr", "38", "Used in fireworks and emergency exit signs"),
            Element("Yttrium", "Y", "39", "Used in LEDs and phosphors"),
            Element("Zirconium", "Zr", "40", "Used in nuclear reactors and as a gemstone substitute"),
            Element("Niobium", "Nb", "41", "Used in jet engines and superconducting magnets"),
            Element("Molybdenum", "Mo", "42", "Strengthens steel, used in high-pressure and high-temperature applications"),
            Element("Technetium", "Tc", "43", "Used in medical diagnostics"),
            Element("Ruthenium", "Ru", "44", "Used in electrical contacts and as a catalyst"),
            Element("Rhodium", "Rh", "45", "Used in mirrors, searchlights, and as a catalyst"),
            Element("Palladium", "Pd", "46", "Used in catalytic converters and electronics"),
            Element("Silver", "Ag", "47", "Conducts electricity, used in jewelry, coins, and photographic films"),
            Element("Cadmium", "Cd", "48", "Used in rechargeable batteries and pigments"),
            Element("Indium", "In", "49", "Used in touch screens and semiconductors"),
            Element("Tin", "Sn", "50", "Used in soldering, tin plating, and alloys like bronze"),
            Element("Antimony", "Sb", "51", "Used in flame-proofing, alloys, and some semiconductors"),
            Element("Tellurium", "Te", "52", "Used in thermoelectric devices and as an alloy additive"),
            Element("Iodine", "I", "53", "Used in disinfectants and pharmaceuticals"),
            Element("Xenon", "Xe", "54", "Used in light bulbs and medical imaging"),
            Element("Cesium", "Cs", "55", "Used in atomic clocks, highly reactive"),
            Element("Barium", "Ba", "56", "Used in drilling fluids, paints, and X-ray imaging"),
            Element("Lanthanum", "La", "57", "Used in camera and telescope lenses"),
            Element("Cerium", "Ce", "58", "Used in catalytic converters and polishing materials"),
            Element("Praseodymium", "Pr", "59", "Used in magnets, lasers, and as a colorant in glasses and enamels"),
            Element("Neodymium", "Nd", "60", "Used in powerful magnets found in microphones and professional loudspeakers"),
            Element("Promethium", "Pm", "61", "Used in nuclear batteries"),
            Element("Samarium", "Sm", "62", "Used in magnets, lasers, and neutron capture"),
            Element("Europium", "Eu", "63", "Used in red and blue phosphors, fluorescent lamps"),
            Element("Gadolinium", "Gd", "64", "Used in MRI contrast agents and X-ray tubes"),
            Element("Terbium", "Tb", "65", "Used in green phosphors, fluorescent lamps, and lasers"),
            Element("Dysprosium", "Dy", "66", "Used in neodymium-based magnets, lasers"),
            Element("Holmium", "Ho", "67", "Used in magnets and lasers"),
            Element("Erbium", "Er", "68", "Used in lasers and vanadium steel"),
            Element("Thulium", "Tm", "69", "Used in portable X-ray machines"),
            Element("Ytterbium", "Yb", "70", "Used in infrared lasers"),
            Element("Lutetium", "Lu", "71", "Used in PET scans and high-refractive index glass"),
            Element("Hafnium", "Hf", "72", "Used in nuclear reactors and semiconductors"),
            Element("Tantalum", "Ta", "73", "Used in electronic components, surgical implants, and mobile phones"),
            Element("Tungsten", "W", "74", "Has the highest melting point of all metals, used in light bulb filaments and cutting tools"),
            Element("Rhenium", "Re", "75", "Used in high-temperature turbine engines and added to nickel-based superalloys"),
            Element("Osmium", "Os", "76", "Used in fountain pen nib tipping, electrical contacts, and in the synthesis of some cancer medications"),
            Element("Iridium", "Ir", "77", "One of the densest metals, used in high-strength alloys and spark plugs"),
            Element("Platinum", "Pt", "78", "Used in catalytic converters, jewelry, and laboratory equipment"),
            Element("Gold", "Au", "79", "Used in jewelry, electronics, and as a monetary standard"),
            Element("Mercury", "Hg", "80", "Used in thermometers, dental fillings, and switches"),
            Element("Thallium", "Tl", "81", "Used in electronic devices, optical glasses, and formerly in rat poisons"),
            Element("Lead", "Pb", "82", "Used in batteries, shields for X-rays, and formerly in paints"),
            Element("Bismuth", "Bi", "83", "Used in Pepto-Bismol, cosmetics, and a few medical procedures"),
            Element("Polonium", "Po", "84", "Used in compact nuclear reactors and found in tobacco smoke as a decay product of radon"),
            Element("Astatine", "At", "85", "Rarely used due to its extreme radioactivity and scarcity"),
            Element("Radon", "Rn", "86", "Radioactive, colorless gas used in some types of cancer treatment"),
            Element("Francium", "Fr", "87", "Extremely rare and radioactive, no significant uses outside of basic scientific research"),
            Element("Radium", "Ra", "88", "Used in the past for luminescent paint and currently for some cancer treatments"),
            Element("Actinium", "Ac", "89", "Used as a neutron source and in radiation therapy"),
            Element("Thorium", "Th", "90", "Used as a nuclear fuel and to make high-quality camera lenses"),
            Element("Protactinium", "Pa", "91", "Used in the study of the reaction mechanisms and in nuclear reactors"),
            Element("Uranium", "U", "92", "Used as fuel in nuclear power plants and nuclear weapons"),
            Element("Neptunium", "Np", "93", "Used in neutron detection equipment"),
            Element("Plutonium", "Pu", "94", "Used in nuclear weapons and as a power source in space missions"),
            Element("Americium", "Am", "95", "Used in smoke detectors and as a neutron source"),
            Element("Curium", "Cm", "96", "Used in X-ray spectrometers for space missions and for studying heavy element production"),
            Element("Berkelium", "Bk", "97", "Has no significant uses outside scientific research"),
            Element("Californium", "Cf", "98", "Used as a neutron source in mining and oil prospecting"),
            Element("Einsteinium", "Es", "99", "Has no significant uses due to its scarcity and radioactivity"),
            Element("Fermium", "Fm", "100", "Used in scientific research"),
            Element("Mendelevium", "Md", "101", "Has no significant uses, primarily used for scientific research"),
            Element("Nobelium", "No", "102", "Has no significant uses, primarily used for scientific research"),
            Element("Lawrencium", "Lr", "103", "Has no significant uses, primarily used for scientific research"),
            Element("Rutherfordium", "Rf", "104", "Has no significant uses, primarily used for scientific research"),
            Element("Dubnium", "Db", "105", "Has no significant uses, primarily used for scientific research"),
            Element("Seaborgium", "Sg", "106", "Has no significant uses, primarily used for scientific research"),
            Element("Bohrium", "Bh", "107", "Has no significant uses, primarily used for scientific research"),
            Element("Hassium", "Hs", "108", "Has no significant uses, primarily used for scientific research"),
            Element("Meitnerium", "Mt", "109", "Has no significant uses, primarily used for scientific research"),
            Element("Darmstadtium", "Ds", "110", "Has no significant uses, primarily used for scientific research"),
            Element("Roentgenium", "Rg", "111", "Has no significant uses, primarily used for scientific research"),
            Element("Copernicium", "Cn", "112", "Has no significant uses, primarily used for scientific research"),
            Element("Nihonium", "Nh", "113", "Has no significant uses, primarily used for scientific research"),
            Element("Flerovium", "Fl", "114", "Has no significant uses, primarily used for scientific research"),
            Element("Moscovium", "Mc", "115", "Has no significant uses, primarily used for scientific research"),
            Element("Livermorium", "Lv", "116", "Has no significant uses, primarily used for scientific research"),
            Element("Tennessine", "Ts", "117", "Has no significant uses, primarily used for scientific research"),
            Element("Oganesson", "Og", "118", "Has no significant uses, primarily used for scientific research")
            // Add other elements...
        ).shuffled().take(10) // Random selection of elements
    }


    private fun showElement(index: Int) {
        val element = elements[index]
        binding.elementName.text = element.name
        binding.elementSymbol.text = "Symbol: ${element.symbol}"
        binding.elementAtomicNumber.text = "Atomic Number: ${element.atomicNumber}"
        binding.elementProperties.text = "Properties: ${element.properties}"
        binding.positionText.text = "${index + 1}/${elements.size}"
    }

    private fun setupNavigation() {
        binding.backButton.setOnClickListener {
            findNavController().navigate(R.id.action_elementDetailsFragment_to_homeFragment)
        }

        binding.previousButton.setOnClickListener {
            if (currentElementIndex > 0) {
                showElement(--currentElementIndex)
            }
        }

        binding.nextButton.setOnClickListener {
            if (currentElementIndex < elements.size - 1) {
                showElement(++currentElementIndex)
            }
        }
    }



    data class Element(
        val name: String,
        val symbol: String,
        val atomicNumber: String,
        val properties: String
    )
}
