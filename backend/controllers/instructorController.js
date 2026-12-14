
const Instructor = require("../models/Instructor");

// CREATE instructor
exports.createInstructor = async (req, res) => {
    try {
        const instructor = new Instructor(req.body);
        await instructor.save();

        res.status(201).json({
            message: "Instructor created successfully",
            data: instructor
        });
    } catch (error) {
        res.status(400).json({ error: error.message });
    }
};

// READ all instructors
exports.getAllInstructors = async (req, res) => {
    try {
        const instructors = await Instructor.find();

        res.status(200).json(instructors);
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
};

// READ instructor by ID
exports.getInstructorById = async (req, res) => {
    try {
        const instructor = await Instructor.findOne({
            id: req.params.id
        });

        if (!instructor) {
            return res.status(404).json({
                message: "Instructor not found"
            });
        }

        res.status(200).json(instructor);
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
};

// UPDATE instructor
exports.updateInstructor = async (req, res) => {
    try {
        const instructor = await Instructor.findOneAndUpdate(
            { id: req.params.id },
            req.body,
            { new: true, runValidators: true }
        );

        if (!instructor) {
            return res.status(404).json({
                message: "Instructor not found"
            });
        }

        res.status(200).json({
            message: "Instructor updated successfully",
            data: instructor
        });
    } catch (error) {
        res.status(400).json({ error: error.message });
    }
};

// DELETE instructor
exports.deleteInstructor = async (req, res) => {
    try {
        const instructor = await Instructor.findOneAndDelete({
            id: req.params.id
        });

        if (!instructor) {
            return res.status(404).json({
                message: "Instructor not found"
            });
        }

        res.status(200).json({
            message: "Instructor deleted successfully"
        });
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
};
