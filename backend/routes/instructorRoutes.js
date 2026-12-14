
const express = require("express");
const router = express.Router();

const {
    createInstructor,
    getAllInstructors,
    getInstructorById,
    updateInstructor,
    deleteInstructor
} = require("../controllers/instructorController");

// GET all instructors
router.get("/", getAllInstructors);

// GET instructor by ID
router.get("/:id", getInstructorById);

// POST create instructor
router.post("/", createInstructor);

// PUT update instructor
router.put("/:id", updateInstructor);

// DELETE instructor
router.delete("/:id", deleteInstructor);

module.exports = router;
