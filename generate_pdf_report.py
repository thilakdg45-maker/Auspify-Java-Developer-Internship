import os
from reportlab.lib.pagesizes import letter
from reportlab.lib import colors
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, Image, PageBreak, HRFlowable
from reportlab.lib.units import inch

def create_pdf_report():
    pdf_path = "Internship_Project_Report.pdf"
    doc = SimpleDocTemplate(
        pdf_path,
        pagesize=letter,
        rightMargin=45,
        leftMargin=45,
        topMargin=45,
        bottomMargin=45
    )

    PRIMARY = colors.HexColor("#0F2043")      # Navy
    SECONDARY = colors.HexColor("#00A3E0")    # Auspify Cyan
    ACCENT = colors.HexColor("#D4AF37")       # Gold
    DARK = colors.HexColor("#2C3E50")         # Charcoal
    LIGHT_BG = colors.HexColor("#F8F9FA")

    styles = getSampleStyleSheet()

    title_style = ParagraphStyle(
        'DocTitle',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=24,
        leading=28,
        textColor=PRIMARY,
        alignment=1,
        spaceAfter=10
    )

    subtitle_style = ParagraphStyle(
        'DocSub',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=12,
        leading=16,
        textColor=SECONDARY,
        alignment=1,
        spaceAfter=15
    )

    h1_style = ParagraphStyle(
        'Heading1_Custom',
        parent=styles['Heading1'],
        fontName='Helvetica-Bold',
        fontSize=15,
        leading=19,
        textColor=PRIMARY,
        spaceBefore=14,
        spaceAfter=8
    )

    body_style = ParagraphStyle(
        'Body_Custom',
        parent=styles['Normal'],
        fontName='Helvetica',
        fontSize=9.5,
        leading=13.5,
        textColor=DARK,
        spaceAfter=6
    )

    bullet_style = ParagraphStyle(
        'Bullet_Custom',
        parent=styles['Normal'],
        fontName='Helvetica',
        fontSize=9.5,
        leading=13.5,
        textColor=DARK,
        leftIndent=15,
        spaceAfter=4
    )

    caption_style = ParagraphStyle(
        'Caption_Custom',
        parent=styles['Normal'],
        fontName='Helvetica-Oblique',
        fontSize=8.5,
        leading=11,
        textColor=colors.HexColor("#6c757d"),
        alignment=1,
        spaceBefore=4,
        spaceAfter=10
    )

    story = []

    # ---------------- COVER / HEADER ----------------
    story.append(Paragraph("AUSPIFY TECHNOLOGIES", subtitle_style))
    story.append(Paragraph("JAVA DEVELOPER INTERNSHIP PROGRAM", title_style))
    story.append(Paragraph("Practical Project Report • Tasks 1, 2, 4, and 6", subtitle_style))
    story.append(HRFlowable(width="100%", thickness=2, color=ACCENT, spaceBefore=4, spaceAfter=15))

    meta_data = [
        [Paragraph("<b>Candidate Name:</b>", body_style), Paragraph("Thilak D G", body_style)],
        [Paragraph("<b>Domain:</b>", body_style), Paragraph("Core Java, OOP, Collections Framework", body_style)],
        [Paragraph("<b>Tasks Completed:</b>", body_style), Paragraph("Task 1 (Easy), Task 2 (Easy), Task 4 (Medium), Task 6 (Advanced)", body_style)],
        [Paragraph("<b>Program:</b>", body_style), Paragraph("4-Week Practical Learning Internship", body_style)],
        [Paragraph("<b>GitHub Repository:</b>", body_style), Paragraph("github.com/thilakdg45-maker/Auspify-Java-Developer-Internship", body_style)],
        [Paragraph("<b>Submission Date:</b>", body_style), Paragraph("November 30, 2026", body_style)]
    ]
    meta_table = Table(meta_data, colWidths=[1.8 * inch, 5.0 * inch])
    meta_table.setStyle(TableStyle([
        ('BACKGROUND', (0,0), (-1,-1), LIGHT_BG),
        ('BOX', (0,0), (-1,-1), 1, SECONDARY),
        ('INNERGRID', (0,0), (-1,-1), 0.5, colors.HexColor("#DEE2E6")),
        ('TOPPADDING', (0,0), (-1,-1), 5),
        ('BOTTOMPADDING', (0,0), (-1,-1), 5),
        ('LEFTPADDING', (0,0), (-1,-1), 8),
        ('RIGHTPADDING', (0,0), (-1,-1), 8),
    ]))
    story.append(meta_table)
    story.append(Spacer(1, 15))

    # ---------------- 1. EXECUTIVE SUMMARY ----------------
    story.append(Paragraph("1. Executive Summary", h1_style))
    story.append(Paragraph(
        "This project report presents the technical specifications, architectural designs, implementation details, "
        "and verification results for four software systems engineered during the 4-week Auspify Technologies "
        "Java Developer Internship. The curriculum requires completing any four out of the six defined tasks. "
        "Tasks 1, 2, 4, and 6 were developed using Java SE 24, applying clean Object-Oriented Programming (OOP) "
        "principles, defensive validation routines, and the Java Collections Framework.",
        body_style
    ))

    # ---------------- 2. TASK 1: STUDENT MANAGEMENT SYSTEM ----------------
    story.append(Paragraph("2. Task 1 (Easy) – Student Management System", h1_style))
    story.append(Paragraph(
        "<b>Objective:</b> Develop a console-based application to manage student records dynamically.<br/>"
        "<b>Workflow Coverage:</b><br/>"
        "• <b>Step 1:</b> Created <code>Student</code> class encapsulating id, name, marks, and auto-computed grades.<br/>"
        "• <b>Step 2:</b> Interactive insertion with validation ensuring unique IDs and valid marks (0-100).<br/>"
        "• <b>Step 3:</b> Structured ASCII table rendering of all student records.<br/>"
        "• <b>Step 4:</b> Search student records by numeric ID.<br/>"
        "• <b>Step 5:</b> Stored records using <code>ArrayList&lt;Student&gt;</code>.",
        body_style
    ))

    t1_imgs = [f for f in os.listdir("Screenshots/task_1_output_screenshots") if f.endswith(".png")]
    if t1_imgs:
        img_path = os.path.join("Screenshots/task_1_output_screenshots", t1_imgs[0])
        story.append(Image(img_path, width=5.5 * inch, height=2.3 * inch))
        story.append(Paragraph("Figure 1: Task 1 Student Management System Console Output", caption_style))

    # ---------------- 3. TASK 2: NUMBER GUESSING GAME ----------------
    story.append(Paragraph("3. Task 2 (Easy) – Number Guessing Game", h1_style))
    story.append(Paragraph(
        "<b>Objective:</b> Create an interactive console game using Java utilities and algorithmic logic.<br/>"
        "<b>Workflow Coverage:</b><br/>"
        "• <b>Step 1:</b> Random number generation using <code>java.util.Random</code>.<br/>"
        "• <b>Step 2:</b> Safe user guess capture with out-of-bound and numeric validation.<br/>"
        "• <b>Step 3:</b> Real-time directional hints ('Too High' / 'Too Low').<br/>"
        "• <b>Step 4:</b> Attempt countdown with difficulty limits (Easy: 10, Medium: 7, Hard: 7).<br/>"
        "• <b>Step 5:</b> Round summaries, best score tracking, and replay functionality.",
        body_style
    ))

    t2_imgs = [f for f in os.listdir("Screenshots/task_2_output_screenshots") if f.endswith(".png")]
    if t2_imgs:
        img_path = os.path.join("Screenshots/task_2_output_screenshots", t2_imgs[0])
        story.append(Image(img_path, width=5.5 * inch, height=2.3 * inch))
        story.append(Paragraph("Figure 2: Task 2 Number Guessing Game Interaction", caption_style))

    story.append(PageBreak())

    # ---------------- 4. TASK 4: BANK MANAGEMENT SYSTEM ----------------
    story.append(Paragraph("4. Task 4 (Medium) – Bank Management System", h1_style))
    story.append(Paragraph(
        "<b>Objective:</b> Develop a secure banking system managing customer accounts, transactions, and audit statements.<br/>"
        "<b>Workflow Coverage:</b><br/>"
        "• <b>Step 1:</b> Created <code>Account</code> class (account number, holder name, account type, balance).<br/>"
        "• <b>Step 2:</b> Atomic deposit and withdrawal operations updating account balances.<br/>"
        "• <b>Step 3:</b> Detailed account overview and balance verification screens.<br/>"
        "• <b>Step 4:</b> Strict transaction validation preventing overdraft, negative amounts, and invalid targets.<br/>"
        "• <b>Step 5:</b> Immutable timestamped transaction ledger via <code>Transaction</code> class.<br/>"
        "• <b>Bonus:</b> Inter-account electronic funds transfer between registered bank accounts.",
        body_style
    ))

    t4_imgs = [f for f in os.listdir("Screenshots/task_4_output_screenshots") if f.endswith(".png")]
    if len(t4_imgs) >= 4:
        img_path = os.path.join("Screenshots/task_4_output_screenshots", t4_imgs[3])
        story.append(Image(img_path, width=5.5 * inch, height=2.3 * inch))
        story.append(Paragraph("Figure 3: Task 4 Account Statement and Audit Ledger", caption_style))

    # ---------------- 5. TASK 6: ONLINE QUIZ APPLICATION ----------------
    story.append(Paragraph("5. Task 6 (Advanced) – Online Quiz Application", h1_style))
    story.append(Paragraph(
        "<b>Objective:</b> Develop a Java-based multiple-choice quiz system with scoring, evaluation, and question reviews.<br/>"
        "<b>Workflow Coverage:</b><br/>"
        "• <b>Step 1:</b> Created <code>Question</code> and <code>Quiz</code> structures holding prompts, choices [A-D], and rationales.<br/>"
        "• <b>Step 2:</b> Displayed formatted multiple-choice questions with clear options.<br/>"
        "• <b>Step 3:</b> Captured and validated user selections.<br/>"
        "• <b>Step 4:</b> Real-time score calculation with percentage and grade rating classification.<br/>"
        "• <b>Step 5:</b> Detailed scorecard and question-by-question review explaining answers.<br/>"
        "• <b>Bonus:</b> Integrated custom quiz builder allowing user-defined question sets.",
        body_style
    ))

    t6_imgs = [f for f in os.listdir("Screenshots/task_6_output_screenshots") if f.endswith(".png")]
    if len(t6_imgs) >= 2:
        img_path = os.path.join("Screenshots/task_6_output_screenshots", t6_imgs[1])
        story.append(Image(img_path, width=5.5 * inch, height=2.3 * inch))
        story.append(Paragraph("Figure 4: Task 6 Quiz Scorecard and Performance Evaluation", caption_style))

    # ---------------- 6. SUBMISSION SUMMARY ----------------
    story.append(Paragraph("6. Submission & Verification Summary", h1_style))
    
    summary_data = [
        [Paragraph("<b>Criteria</b>", body_style), Paragraph("<b>Verification Status</b>", body_style), Paragraph("<b>Remarks</b>", body_style)],
        [Paragraph("Task Completion", body_style), Paragraph("100% (4 / 4 Tasks)", body_style), Paragraph("Tasks 1, 2, 4, and 6 completely functional", body_style)],
        [Paragraph("Code Quality", body_style), Paragraph("High / Industry Standard", body_style), Paragraph("OOP encapsulation, defensive input validation", body_style)],
        [Paragraph("Terminal UI", body_style), Paragraph("Formatted & Clean", body_style), Paragraph("ASCII menus, tables, and intuitive navigation", body_style)],
        [Paragraph("Version Control", body_style), Paragraph("GitHub Published", body_style), Paragraph("Public repo with full commit history", body_style)]
    ]
    summary_table = Table(summary_data, colWidths=[1.8 * inch, 2.0 * inch, 3.0 * inch])
    summary_table.setStyle(TableStyle([
        ('BACKGROUND', (0,0), (-1,0), SECONDARY),
        ('TEXTCOLOR', (0,0), (-1,0), colors.white),
        ('BOX', (0,0), (-1,-1), 1, PRIMARY),
        ('INNERGRID', (0,0), (-1,-1), 0.5, colors.HexColor("#DEE2E6")),
        ('TOPPADDING', (0,0), (-1,-1), 4),
        ('BOTTOMPADDING', (0,0), (-1,-1), 4),
        ('LEFTPADDING', (0,0), (-1,-1), 6),
        ('RIGHTPADDING', (0,0), (-1,-1), 6),
    ]))
    story.append(summary_table)

    story.append(Spacer(1, 15))
    story.append(Paragraph(
        "<b>Repository URL:</b> <font color='#00A3E0'><u>https://github.com/thilakdg45-maker/Auspify-Java-Developer-Internship</u></font>",
        body_style
    ))

    doc.build(story)
    print(f"PDF report generated successfully at: {pdf_path}")

if __name__ == "__main__":
    create_pdf_report()
