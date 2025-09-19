## Survivor Simulation 

----

### Overview so far (w/some refactor):
This project is a Java-based survival simulation. It models different survivor types, items, and actions in an 
object-oriented way, with unit tests validating interactions. The focus was practicing OOP, design patterns, and 
Maven project setup. This led to creating a working slice that’s both testable now and easy to extend later.

#### Survivors and Roles
The `Survivor` class is abstract, which prevents creating incomplete or “generic” survivors without a defined role. 
This ensures every survivor instance should be valid by design. All fields are private with controlled getters, keeping state 
changes deliberate and contained. `maxWeight` is calculated on demand from the Strength attribute rather than stored, so 
it’s always accurate even if attributes change in the future. Skills are stored in an `EnumSet<Skill>` to avoid 
duplicates and keep lookups efficient.

Gear is managed internally with `load()` and `unLoad()` methods that check capacity before adding items. Each role 
subclass (`CareGiver`, `Hero`, `Outlaw`) defines its own default attributes and skills, so creating a role requires 
only a name and guarantees consistent starting value, though extending it to more classes in the future would require 
additional design decisions, which starts to move closer toward game development territory

#### Actions
Actions are kept separate from survivors. Survivors know their stats and inventory; actions know how to use those 
stats to determine effectiveness. This separation means it can be upgraded in the action system later without rewriting 
survivor logic. The current `WeightedAction` implementation is deliberately simple: it calculates a base score from a 
dot-product of survivor attributes and integer weights, then adds a flat per-skill bonus. While basic, this structure
(should) mirror how a more complex weighted formula could be integrated later (I hope), making it easy to swap the calculation for the full 
percentage-based logic when ready.

#### Design Choices So Far
The structure is designed to be modular:
 - `Survivors` manage their own state and equipment.
 - `Items` define their own properties.
 - `Actions` encapsulate the rules for evaluating performance.

This separation of concerns keeps each part of the system focused and easier to reason about. It also means new 
features, such as enforcing required items or introducing new action types, can be added without risking 
regressions in unrelated areas.

#### Next Steps
The plan moving forward is to:
 - Introduce item subclasses (`Weapon`, `Tool`, `Consumable`) with their own specific fields.
 - Add exceptions (`InvalidLoadException`, `InvalidActionException`) to enforce hard gameplay rules.
 - Implement the complete weighted calculation with percentage-based weights, skill multipliers, and required item checks.
 - Optionally, add attribute progression for survivors who perform actions.