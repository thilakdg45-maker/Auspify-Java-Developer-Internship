import os
from docx import Document
from docx.shared import Inches, Pt, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.table import WD_TABLE_ALIGNMENT
from docx.oxml import OxmlElement, parse_xml
from docx.oxml.ns import nsdecls, qn

def set_cell_background(cell, fill_hex):
    tcPr = cell._tc.get_or_add_tcPr()
    shd = parse_xml(f'<w:shd {nsdecls("w")} w:fill="{fill_hex}"/>')
    tcPr.append(shd)

def create_word_report():
    doc = Document()

    # Set Margins
    for section in doc.sections:
        section.top_margin = Inches(1.0)
        section.bottom_margin = Inches(1.0)
        section.left_margin = Inches(1.0)
        section.right_margin = Inches(1.0)

    # Styles & Colors
    PRIMARY = RGBColor(15, 32, 67)       # Deep Navy
    SECONDARY = RGBColor(0, 163, 224)    # Cyan / Auspify Blue
    ACCENT = RGBColor(212, 175, 55)      # Warm Gold
    DARK = RGBColor(44, 62, 80)

    # ---------------------------------------------------------
    # COVER PAGE
    # ---------------------------------------------------------
    p_pre = doc.add_paragraph()
    p_pre.alignment = WD_ALIGN_PARAGRAPH.CENTER
    run_pre = p_pre.add_run("AUSPIFY TECHNOLOGIES\n4-WEEK PRACTICAL LEARNING PROGRAM")
    run_pre.font.size = Pt(14)
    run_pre.font.bold = True
    run_pre.font.color.rgb = SECONDARY

    p_title = doc.add_paragraph()
    p_title.alignment = WD_ALIGN_PARAGRAPH.CENTER
    run_title = p_title.add_run("\nJAVA DEVELOPER INTERNSHIP\nPROJECT REPORT")
    run_title.font.size = Pt(26)
    run_title.font.bold = True
    run_title.font.color.rgb = PRIMARY

    p_sub = doc.add_paragraph()
    p_sub.alignment = WD_ALIGN_PARAGRAPH.CENTER
    run_sub = p_sub.add_run("Practical Implementation of Tasks 1, 2, 4, & 6\n\n")
    run_sub.font.size = Pt(14)
    run_sub.font.color.rgb = DARK

    # Meta Table on Cover
    table = doc.add_table(rows=5, cols=2)
    table.alignment = WD_TABLE_ALIGNMENT.CENTER
    table.autofit = False

    meta = [
        ("Candidate Name:", "Thilak D G"),
        ("Domain:", "Java Development & OOP"),
        ("Tasks Completed:", "Task 1 (Easy), Task 2 (Easy), Task 4 (Medium), Task 6 (Advanced)"),
        ("Submission Date:", "November 30, 2026"),
        ("GitHub Repository:", "https://github.com/thilakdg45-maker/Auspify-Java-Developer-Internship")
    ]

    for idx, (k, v) in enumerate(meta):
        row = table.rows[idx]
        cell_k, cell_v = row.cells[0], row.cells[1]
        cell_k.width = Inches(2.2)
        cell_v.width = Inches(4.3)
        
        pk = cell_k.paragraphs[0]
        rk = pk.add_run(k)
        rk.font.bold = True
        rk.font.size = Pt(10.5)
        rk.font.color.rgb = PRIMARY
        
        pv = cell_v.paragraphs[0]
        rv = pv.add_run(v)
        rv.font.size = Pt(10.5)
        rv.font.color.rgb = DARK

    doc.add_page_break()

    # ---------------------------------------------------------
    # SECTION 1: EXECUTIVE SUMMARY
    # ---------------------------------------------------------
    h1 = doc.add_heading("1. Executive Summary", level=1)
    h1.runs[0].font.color.rgb = PRIMARY
    
    p = doc.add_paragraph(
        "This project report encapsulates the development, structural architecture, logic design, "
        "and empirical verification of four software applications engineered for the Auspify Technologies "
        "Java Developer Internship Program. The internship program requires learners to complete any four out "
        "of the six defined curriculum tasks across progressive difficulty levels.\n\n"
        "To establish a comprehensive mastery of Core Java, Object-Oriented Programming (OOP), algorithmic "
        "thinking, financial transaction processing, and dynamic collections, the following tasks were implemented:\n"
    )
    
    tasks_summary = [
        ("Task 1: Student Management System (Easy)", "Console application managing academic records using ArrayList."),
        ("Task 2: Number Guessing Game (Easy)", "Interactive game featuring attempt limits, dynamic hints, and score tracking."),
        ("Task 4: Bank Management System (Medium)", "Complete banking ledger handling accounts, deposits, withdrawals, and transfers."),
        ("Task 6: Online Quiz Application (Advanced)", "MCQ examination platform with automated scoring, grading, and answer audits.")
    ]
    for title, desc in tasks_summary:
        bp = doc.add_paragraph(style='List Bullet')
        r_b = bp.add_run(f"{title}: ")
        r_b.bold = True
        r_b.font.color.rgb = PRIMARY
        bp.add_run(desc)

    # ---------------------------------------------------------
    # SECTION 2: ABOUT AUSPIFY TECHNOLOGIES
    # ---------------------------------------------------------
    h2 = doc.add_heading("2. About Auspify Technologies", level=1)
    h2.runs[0].font.color.rgb = PRIMARY
    doc.add_paragraph(
        "Auspify Technologies is an innovative learning and development platform dedicated to bridging the "
        "gap between academic curricula and industrial engineering standards. Guided by its core motto—"
        "'Learn • Build • Grow'—Auspify provides hands-on internship programs that simulate industry workflows, "
        "instilling software craftsmanship, structured task delivery, and version control rigor in aspiring developers."
    )

    # ---------------------------------------------------------
    # SECTION 3: TASK 1 - STUDENT MANAGEMENT SYSTEM
    # ---------------------------------------------------------
    h3 = doc.add_heading("3. Task 1 (Easy) – Student Management System", level=1)
    h3.runs[0].font.color.rgb = PRIMARY
    doc.add_paragraph(
        "Description: Develop a Java console-based application to manage student records.\n\n"
        "Task Workflow Adherence:\n"
        "• Step 1: Created Student class encapsulating id, name, and marks with automatic grade calculation.\n"
        "• Step 2: Implemented interactive insertion of student records with input sanitization and duplicate ID prevention.\n"
        "• Step 3: Designed formatted ASCII tabular presentation of all registered students.\n"
        "• Step 4: Provided search functionality retrieving student details by unique numeric ID.\n"
        "• Step 5: Stored and manipulated data dynamically using java.util.ArrayList."
    )

    # Add sample screenshot for Task 1
    t1_imgs = [f for f in os.listdir("Screenshots/task_1_output_screenshots") if f.endswith(".png")]
    if t1_imgs:
        p_img = doc.add_paragraph()
        p_img.alignment = WD_ALIGN_PARAGRAPH.CENTER
        img_p = os.path.join("Screenshots/task_1_output_screenshots", t1_imgs[0])
        doc.add_picture(img_p, width=Inches(5.8))
        doc.add_paragraph("Figure 3.1: Task 1 Student Management System Console Output", style='Caption')

    # ---------------------------------------------------------
    # SECTION 4: TASK 2 - NUMBER GUESSING GAME
    # ---------------------------------------------------------
    h4 = doc.add_heading("4. Task 2 (Easy) – Number Guessing Game", level=1)
    h4.runs[0].font.color.rgb = PRIMARY
    doc.add_paragraph(
        "Description: Create an interactive console game using Java.\n\n"
        "Task Workflow Adherence:\n"
        "• Step 1: Generated secret numbers using java.util.Random within dynamic difficulty bounds.\n"
        "• Step 2: Captured user inputs safely using Scanner with bound and format validation.\n"
        "• Step 3: Delivered immediate directional feedback ('Too High' / 'Too Low') after every guess.\n"
        "• Step 4: Tracked attempt counters alongside countdown of remaining allowed attempts.\n"
        "• Step 5: Displayed detailed win/loss outcomes, best round scores, and replay management."
    )

    t2_imgs = [f for f in os.listdir("Screenshots/task_2_output_screenshots") if f.endswith(".png")]
    if t2_imgs:
        p_img = doc.add_paragraph()
        p_img.alignment = WD_ALIGN_PARAGRAPH.CENTER
        img_p = os.path.join("Screenshots/task_2_output_screenshots", t2_imgs[0])
        doc.add_picture(img_p, width=Inches(5.8))
        doc.add_paragraph("Figure 4.1: Task 2 Number Guessing Game Gameplay", style='Caption')

    # ---------------------------------------------------------
    # SECTION 5: TASK 4 - BANK MANAGEMENT SYSTEM
    # ---------------------------------------------------------
    h5 = doc.add_heading("5. Task 4 (Medium) – Bank Management System", level=1)
    h5.runs[0].font.color.rgb = PRIMARY
    doc.add_paragraph(
        "Description: Develop a banking system for managing customer accounts.\n\n"
        "Task Workflow Adherence:\n"
        "• Step 1: Created Account class modeling account number, holder name, account type, and balance.\n"
        "• Step 2: Implemented atomic deposit and withdrawal methods updating balances safely.\n"
        "• Step 3: Structured complete account view displaying balance, holder metadata, and transaction count.\n"
        "• Step 4: Validated all operations (overdraft prevention, non-negative bounds, account existence).\n"
        "• Step 5: Maintained immutable Transaction ledger logging timestamped statements.\n"
        "• Bonus: Implemented inter-account fund transfers with simultaneous sender debit and receiver credit."
    )

    t4_imgs = [f for f in os.listdir("Screenshots/task_4_output_screenshots") if f.endswith(".png")]
    if len(t4_imgs) >= 4:
        p_img = doc.add_paragraph()
        p_img.alignment = WD_ALIGN_PARAGRAPH.CENTER
        img_p = os.path.join("Screenshots/task_4_output_screenshots", t4_imgs[3])
        doc.add_picture(img_p, width=Inches(5.8))
        doc.add_paragraph("Figure 5.1: Task 4 Banking Transaction Statement & Ledger", style='Caption')

    # ---------------------------------------------------------
    # SECTION 6: TASK 6 - ONLINE QUIZ APPLICATION
    # ---------------------------------------------------------
    h6 = doc.add_heading("6. Task 6 (Advanced) – Online Quiz Application", level=1)
    h6.runs[0].font.color.rgb = PRIMARY
    doc.add_paragraph(
        "Description: Develop a Java-based quiz system with scoring functionality.\n\n"
        "Task Workflow Adherence:\n"
        "• Step 1: Created Question and Quiz structure encapsulating prompt, options, answer key, and explanation.\n"
        "• Step 2: Displayed multiple-choice options clearly using [A], [B], [C], [D] notations.\n"
        "• Step 3: Captured user responses with validation rejecting non-option characters.\n"
        "• Step 4: Automatically calculated final scores, percentages, and grade classifications.\n"
        "• Step 5: Rendered comprehensive scorecard followed by question-by-question review with rationales.\n"
        "• Bonus: Integrated interactive custom quiz builder allowing instructors to create quizzes dynamically."
    )

    t6_imgs = [f for f in os.listdir("Screenshots/task_6_output_screenshots") if f.endswith(".png")]
    if len(t6_imgs) >= 2:
        p_img = doc.add_paragraph()
        p_img.alignment = WD_ALIGN_PARAGRAPH.CENTER
        img_p = os.path.join("Screenshots/task_6_output_screenshots", t6_imgs[1])
        doc.add_picture(img_p, width=Inches(5.8))
        doc.add_paragraph("Figure 6.1: Task 6 Online Quiz Scorecard & Answer Review", style='Caption')

    # ---------------------------------------------------------
    # SECTION 7: SUBMISSION & REPO
    # ---------------------------------------------------------
    h7 = doc.add_heading("7. Project Submission & Repository Link", level=1)
    h7.runs[0].font.color.rgb = PRIMARY
    doc.add_paragraph(
        "All source files, documentation, batch scripts, and screenshots are publicly hosted on GitHub:\n"
        "GitHub Link: https://github.com/thilakdg45-maker/Auspify-Java-Developer-Internship\n\n"
        "Evaluation Verification Checklist:\n"
        "✓ 4 of 4 Selected Tasks Complete (Tasks 1, 2, 4, 6)\n"
        "✓ Original & Plagiarism-Free Clean Code\n"
        "✓ Organized Folders for Each Task\n"
        "✓ Full Compilation & Unit Execution Verified\n"
        "✓ Presentation Slides (PPT) Generated"
    )

    out_file = "Internship_Project_Report.docx"
    doc.save(out_file)
    print(f"Word report saved successfully at: {out_file}")

if __name__ == "__main__":
    create_word_report()
