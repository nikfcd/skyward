package com.skyward.iscwaielrsh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class ZaqwEncyclopediaEntry(
    val title: String,
    val emoji: String,
    val shortDesc: String,
    val fullDesc: String
)

class QwrtEncyclopediaActivity : AppCompatActivity() {
    
    private val entries = listOf(
        ZaqwEncyclopediaEntry(
            "History of Flight",
            "📜",
            "The story of human aviation",
            "Aviation history began with the Wright Brothers' first powered flight on December 17, 1903, at Kitty Hawk, North Carolina. This 12-second flight covered 120 feet and marked the beginning of modern aviation. Since then, aviation has evolved from simple wooden biplanes to supersonic jets and spacecraft. Key milestones include Charles Lindbergh's transatlantic flight in 1927, the jet age beginning in the 1950s, and the moon landing in 1969. Today, aviation connects the world with thousands of daily flights carrying millions of passengers."
        ),
        ZaqwEncyclopediaEntry(
            "Aircraft Types",
            "✈️",
            "Different categories of aircraft",
            "Aircraft come in many types: Commercial airliners transport passengers (like Boeing 737, Airbus A380); Cargo planes carry freight; Fighter jets are military aircraft for combat; Helicopters use rotors for vertical flight; Gliders fly without engines; Ultralight aircraft are small recreational planes; Seaplanes can land on water; Business jets for private travel. Each type is designed for specific missions and uses different technologies. Modern commercial aircraft can carry 400+ passengers and fly 8,000+ miles non-stop."
        ),
        ZaqwEncyclopediaEntry(
            "How Planes Fly",
            "🛫",
            "The physics of flight",
            "Airplanes fly using four forces: Lift (upward force created by wings), Weight (gravity pulling down), Thrust (forward force from engines), and Drag (air resistance). Wings create lift through Bernoulli's principle - air moves faster over the curved top surface, creating lower pressure above the wing. The angle of attack (wing angle to airflow) also generates lift. Engines provide thrust to overcome drag. Control surfaces (ailerons, rudder, elevator) allow pilots to maneuver. Flaps and slats increase lift for takeoff and landing."
        ),
        ZaqwEncyclopediaEntry(
            "Cockpit Instruments",
            "🎛️",
            "Flight instruments explained",
            "Key cockpit instruments include: Altimeter (shows altitude above sea level), Airspeed Indicator (displays aircraft speed), Artificial Horizon (shows aircraft attitude), Vertical Speed Indicator (rate of climb/descent), Compass and Heading Indicator (direction), Turn Coordinator (rate of turn), Engine gauges (RPM, temperature, fuel, oil pressure). Modern aircraft use glass cockpits with digital displays showing all information on screens. Navigation systems include GPS, autopilot, and traffic collision avoidance systems (TCAS)."
        ),
        ZaqwEncyclopediaEntry(
            "Air Traffic Control",
            "📡",
            "Managing the skies",
            "Air Traffic Control (ATC) ensures safe, orderly flight operations. Controllers work in towers (managing takeoffs/landings), terminal radar approach control (TRACON - handling aircraft near airports), and en route centers (managing high-altitude cruising aircraft). They use radar, radio communication, and computer systems to track aircraft, maintain separation, sequence arrivals, and provide weather information. Pilots must follow ATC instructions and communicate using standard phraseology. The system handles over 100,000 flights daily worldwide."
        ),
        ZaqwEncyclopediaEntry(
            "Commercial Aviation",
            "🛩️",
            "The airline industry",
            "Commercial aviation transports over 4 billion passengers annually. Major aircraft manufacturers include Boeing and Airbus. Airlines operate hub-and-spoke networks or point-to-point routes. Modern jets cruise at 35,000-42,000 feet at speeds around 500-600 mph. A typical flight crew includes pilots, flight attendants, and ground support. Airlines prioritize safety with rigorous training, maintenance, and regulations. The industry faces challenges including fuel costs, competition, environmental concerns, and adapting to new technologies like electric aircraft."
        ),
        ZaqwEncyclopediaEntry(
            "Aviation Weather",
            "🌤️",
            "Weather's impact on flight",
            "Weather significantly affects aviation safety. Pilots must understand: Visibility and cloud ceilings (IFR vs VFR conditions), Wind (affects takeoff, landing, fuel consumption), Thunderstorms (contain severe turbulence, lightning, hail), Icing conditions (ice on wings reduces lift), Wind shear (sudden wind changes), Fog (reduces visibility). Weather services provide forecasts (METARs, TAFs), radar imagery, and real-time conditions. Modern aircraft have weather radar and can often fly above bad weather. Pilots receive weather briefings before each flight."
        ),
        ZaqwEncyclopediaEntry(
            "Jet Engines",
            "🔥",
            "Powering modern aircraft",
            "Jet engines work by compressing air, mixing it with fuel, igniting the mixture, and expelling hot gases for thrust. Types include: Turbofan (most common, used on airliners - bypass air around core), Turbojet (all air goes through core - military use), Turboprop (drives propeller - regional aircraft), Turboshaft (drives helicopter rotor). Modern turbofans are highly efficient with bypass ratios of 9:1 or higher. They're incredibly reliable and can run 20+ years with proper maintenance. A large turbofan produces 70,000+ pounds of thrust."
        ),
        ZaqwEncyclopediaEntry(
            "Airport Operations",
            "🏢",
            "How airports work",
            "Airports are complex facilities with runways, taxiways, terminals, and support buildings. Operations include: Passenger check-in and security screening, Baggage handling systems, Aircraft fueling and maintenance, Ground transportation (tugs, fuel trucks, catering), Air traffic control tower, Emergency services (fire, medical). Large airports handle 100+ million passengers yearly. Runway configurations depend on wind and traffic. Gates connect aircraft to terminals. Behind the scenes: cargo operations, customs, meteorology, and countless support services keep aviation running 24/7."
        ),
        ZaqwEncyclopediaEntry(
            "Flight Training",
            "🎓",
            "Becoming a pilot",
            "Pilot training involves ground school (theory: aerodynamics, weather, navigation, regulations) and flight training. Student pilots learn in small aircraft, progressing through solo flights, cross-country navigation, and night flying. Certifications include: Private Pilot License (recreational flying), Commercial Pilot License (flying for hire), Airline Transport Pilot (airline captain). Training requires 40-250+ hours depending on the certificate. Pilots must pass written exams, practical flight tests, and maintain currency with regular flights and medical exams. Many pilots start young and train throughout their careers."
        ),
        ZaqwEncyclopediaEntry(
            "Aviation Safety",
            "🛡️",
            "Keeping the skies safe",
            "Aviation is the safest form of transportation due to rigorous safety protocols: Aircraft are engineered with redundant systems (multiple backups); Maintenance follows strict schedules and inspection programs; Pilots undergo extensive training and regular check rides; Air traffic control prevents collisions; Weather monitoring and avoidance; Black boxes record flight data and cockpit audio; Accident investigations improve future safety. The accident rate has decreased dramatically over decades. Modern jets have multiple independent systems for flight controls, hydraulics, electrical, and navigation."
        ),
        ZaqwEncyclopediaEntry(
            "Famous Aircraft",
            "🏆",
            "Legendary planes",
            "Iconic aircraft in history: Spirit of St. Louis (Lindbergh's transatlantic flight), Spitfire (WWII fighter), Boeing 747 (revolutionized long-distance travel), Concorde (supersonic passenger jet), SR-71 Blackbird (fastest jet), Wright Flyer (first powered flight), Douglas DC-3 (transformed airlines), F-16 Fighting Falcon (modern fighter), Cessna 172 (most produced aircraft), Space Shuttle (reusable spacecraft). Each represents breakthroughs in design, engineering, or operational capability. These aircraft pushed boundaries and inspired generations of aviators and engineers."
        )
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qwrt_encyclopedia)
        
        val recyclerView: RecyclerView = findViewById(R.id.recyclerEncyclopedia)
        val btnBack: Button = findViewById(R.id.btnBack)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = PoiuEncyclopediaAdapter(entries) { entry ->
            showEntryDetail(entry)
        }
        
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun showEntryDetail(entry: ZaqwEncyclopediaEntry) {
        AlertDialog.Builder(this)
            .setTitle("${entry.emoji} ${entry.title}")
            .setMessage(entry.fullDesc)
            .setPositiveButton("Close", null)
            .show()
    }
}

class PoiuEncyclopediaAdapter(
    private val entries: List<ZaqwEncyclopediaEntry>,
    private val onItemClick: (ZaqwEncyclopediaEntry) -> Unit
) : RecyclerView.Adapter<PoiuEncyclopediaAdapter.ViewHolder>() {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmoji: TextView = view.findViewById(R.id.tvEntryEmoji)
        val tvTitle: TextView = view.findViewById(R.id.tvEntryTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvEntryDesc)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_encyclopedia, parent, false)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = entries[position]
        holder.tvEmoji.text = entry.emoji
        holder.tvTitle.text = entry.title
        holder.tvDesc.text = entry.shortDesc
        holder.itemView.setOnClickListener {
            onItemClick(entry)
        }
    }
    
    override fun getItemCount() = entries.size
}

